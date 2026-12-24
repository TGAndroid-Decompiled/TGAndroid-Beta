package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class lj8 extends kn8 {
    public final rj8 a;

    public lj8(rj8 rj8Var) {
        this.a = rj8Var;
    }

    @Override
    public final int D(int i, fsc fscVar) {
        int b0;
        boolean z;
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        ArrayList arrayList2 = rj8Var.c;
        mv6 mv6Var = rj8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (mv6Var != null) {
            if (i >= 0 && i < mv6Var.e.size()) {
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                b0 = rj8Var.b0(-1, xv6Var);
                if (b0 == -1) {
                    xv6Var.s = fscVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(xv6Var.C));
                    z = true;
                } else {
                    xv6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            bw6 bw6Var = (bw6) arrayList.get(i);
            b0 = rj8Var.b0(-1, bw6Var);
            if (b0 == -1) {
                bw6Var.s = fscVar;
                b0 = arrayList2.indexOf(bw6Var.B);
                z = true;
            } else {
                bw6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = rj8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = rj8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                li8 li8Var = (li8) childAt;
                if (rj8Var.e) {
                    i2 = b0;
                }
                li8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        rj8Var.n0(i3);
        rj8Var.t0.h();
        return b0;
    }

    @Override
    public final void F() {
        rj8 rj8Var = this.a;
        int childCount = rj8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rj8Var.L.getChildAt(i);
            if (childAt instanceof li8) {
                ((li8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        mv6 mv6Var = rj8Var.K;
        if (rj8Var.b.isEmpty()) {
            if (mv6Var != null) {
                if (i >= 0 && i < mv6Var.e.size()) {
                    xv6 xv6Var = (xv6) mv6Var.e.get(i);
                    xv6Var.s = fscVar;
                    rj8Var.b0(-1, xv6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                bw6 bw6Var = (bw6) arrayList.get(i);
                bw6Var.s = fscVar;
                rj8Var.b0(-1, bw6Var);
            } else {
                return;
            }
        }
        rj8Var.j0(i2, z);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rj8 rj8Var = this.a;
        li8 d0 = rj8Var.d0(i);
        if (d0 != null) {
            mf0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            rn8 rn8Var = new rn8();
            rn8Var.b = iArr[0];
            rn8Var.c = iArr[1];
            rn8Var.d = rj8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            rn8Var.a = imageReceiver;
            rn8Var.e = imageReceiver.o();
            rn8Var.k = d0.getScale();
            d0.k(false);
            return rn8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.c;
        HashMap hashMap = rj8Var.b;
        if (obj instanceof xv6) {
            obj2 = Integer.valueOf(((xv6) obj).C);
        } else if (obj instanceof bw6) {
            obj2 = ((bw6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (rj8Var.e) {
                rj8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        rj8 rj8Var = this.a;
        mv6 mv6Var = rj8Var.K;
        li8 d0 = rj8Var.d0(i);
        if (d0 != null) {
            if (mv6Var != null) {
                mf0 imageView = d0.getImageView();
                imageView.r();
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                String str = xv6Var.c;
                int i2 = xv6Var.C;
                if (str != null) {
                    imageView.p(str, null, p0c.L4);
                    return;
                } else if (xv6Var.I != null) {
                    imageView.s(xv6Var.J, xv6Var.K, true);
                    if (xv6Var.b && !xv6Var.d()) {
                        StringBuilder m = nu9.m(i2, "vthumb://", ":");
                        m.append(xv6Var.I);
                        imageView.p(m.toString(), null, p0c.L4);
                        return;
                    }
                    StringBuilder m2 = nu9.m(i2, "thumb://", ":");
                    m2.append(xv6Var.I);
                    imageView.p(m2.toString(), null, p0c.L4);
                    return;
                } else {
                    imageView.setImageDrawable(p0c.L4);
                    return;
                }
            }
            d0.i((bw6) rj8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        rj8 rj8Var = this.a;
        int childCount = rj8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rj8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                li8 li8Var = (li8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                mv6 mv6Var = rj8Var.K;
                if (mv6Var == null ? !(intValue < 0 || intValue >= rj8Var.f.size()) : !(intValue < 0 || intValue >= mv6Var.e.size())) {
                    if (intValue == i) {
                        li8Var.k(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final ArrayList d() {
        return this.a.c;
    }

    @Override
    public final iu5 k(int i) {
        li8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        rj8 rj8Var = this.a;
        rj8Var.t0.q(0, true, true);
        rj8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        rj8 rj8Var = this.a;
        ArrayList arrayList = rj8Var.f;
        HashMap hashMap = rj8Var.b;
        mv6 mv6Var = rj8Var.K;
        if (mv6Var != null) {
            if (i >= 0 && i < mv6Var.e.size() && hashMap.containsKey(Integer.valueOf(((xv6) mv6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((bw6) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.F;
    }
}
