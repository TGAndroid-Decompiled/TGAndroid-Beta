package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tf8 extends qj8 {
    public final zf8 a;

    public tf8(zf8 zf8Var) {
        this.a = zf8Var;
    }

    @Override
    public final int D(int i, lmc lmcVar) {
        int b0;
        boolean z;
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        ArrayList arrayList2 = zf8Var.c;
        ss6 ss6Var = zf8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (ss6Var != null) {
            if (i >= 0 && i < ss6Var.e.size()) {
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                b0 = zf8Var.b0(-1, ct6Var);
                if (b0 == -1) {
                    ct6Var.s = lmcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ct6Var.C));
                    z = true;
                } else {
                    ct6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            gt6 gt6Var = (gt6) arrayList.get(i);
            b0 = zf8Var.b0(-1, gt6Var);
            if (b0 == -1) {
                gt6Var.s = lmcVar;
                b0 = arrayList2.indexOf(gt6Var.B);
                z = true;
            } else {
                gt6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = zf8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = zf8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                se8 se8Var = (se8) childAt;
                if (zf8Var.e) {
                    i2 = b0;
                }
                se8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        zf8Var.n0(i3);
        zf8Var.t0.g();
        return b0;
    }

    @Override
    public final void F() {
        zf8 zf8Var = this.a;
        int childCount = zf8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zf8Var.L.getChildAt(i);
            if (childAt instanceof se8) {
                ((se8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        ss6 ss6Var = zf8Var.K;
        if (zf8Var.b.isEmpty()) {
            if (ss6Var != null) {
                if (i >= 0 && i < ss6Var.e.size()) {
                    ct6 ct6Var = (ct6) ss6Var.e.get(i);
                    ct6Var.s = lmcVar;
                    zf8Var.b0(-1, ct6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                gt6 gt6Var = (gt6) arrayList.get(i);
                gt6Var.s = lmcVar;
                zf8Var.b0(-1, gt6Var);
            } else {
                return;
            }
        }
        zf8Var.j0(i2, z);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zf8 zf8Var = this.a;
        se8 d0 = zf8Var.d0(i);
        if (d0 != null) {
            gf0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            xj8 xj8Var = new xj8();
            xj8Var.b = iArr[0];
            xj8Var.c = iArr[1];
            xj8Var.d = zf8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            xj8Var.a = imageReceiver;
            xj8Var.e = imageReceiver.p();
            xj8Var.k = d0.getScale();
            d0.h(false);
            return xj8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.c;
        HashMap hashMap = zf8Var.b;
        if (obj instanceof ct6) {
            obj2 = Integer.valueOf(((ct6) obj).C);
        } else if (obj instanceof gt6) {
            obj2 = ((gt6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (zf8Var.e) {
                zf8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        zf8 zf8Var = this.a;
        ss6 ss6Var = zf8Var.K;
        se8 d0 = zf8Var.d0(i);
        if (d0 != null) {
            if (ss6Var != null) {
                gf0 imageView = d0.getImageView();
                imageView.r();
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                String str = ct6Var.c;
                int i2 = ct6Var.C;
                if (str != null) {
                    imageView.p(str, null, svb.R4);
                    return;
                } else if (ct6Var.I != null) {
                    imageView.s(ct6Var.J, ct6Var.K, true);
                    if (ct6Var.b && !ct6Var.d()) {
                        StringBuilder m = to9.m(i2, "vthumb://", ":");
                        m.append(ct6Var.I);
                        imageView.p(m.toString(), null, svb.R4);
                        return;
                    }
                    StringBuilder m2 = to9.m(i2, "thumb://", ":");
                    m2.append(ct6Var.I);
                    imageView.p(m2.toString(), null, svb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(svb.R4);
                    return;
                }
            }
            d0.f((gt6) zf8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        zf8 zf8Var = this.a;
        int childCount = zf8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zf8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                se8 se8Var = (se8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ss6 ss6Var = zf8Var.K;
                if (ss6Var == null ? !(intValue < 0 || intValue >= zf8Var.f.size()) : !(intValue < 0 || intValue >= ss6Var.e.size())) {
                    if (intValue == i) {
                        se8Var.h(true);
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
    public final vr5 k(int i) {
        se8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        zf8 zf8Var = this.a;
        zf8Var.t0.q(0, true, true);
        zf8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        zf8 zf8Var = this.a;
        ArrayList arrayList = zf8Var.f;
        HashMap hashMap = zf8Var.b;
        ss6 ss6Var = zf8Var.K;
        if (ss6Var != null) {
            if (i >= 0 && i < ss6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ct6) ss6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((gt6) arrayList.get(i)).B)) {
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
