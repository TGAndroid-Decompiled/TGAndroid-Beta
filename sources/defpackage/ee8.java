package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ee8 extends bi8 {
    public final ke8 a;

    public ee8(ke8 ke8Var) {
        this.a = ke8Var;
    }

    @Override
    public final int D(int i, pkc pkcVar) {
        int b0;
        boolean z;
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        ArrayList arrayList2 = ke8Var.c;
        bs6 bs6Var = ke8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (bs6Var != null) {
            if (i >= 0 && i < bs6Var.e.size()) {
                ls6 ls6Var = (ls6) bs6Var.e.get(i);
                b0 = ke8Var.b0(-1, ls6Var);
                if (b0 == -1) {
                    ls6Var.s = pkcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ls6Var.C));
                    z = true;
                } else {
                    ls6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            ps6 ps6Var = (ps6) arrayList.get(i);
            b0 = ke8Var.b0(-1, ps6Var);
            if (b0 == -1) {
                ps6Var.s = pkcVar;
                b0 = arrayList2.indexOf(ps6Var.B);
                z = true;
            } else {
                ps6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ke8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = ke8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                dd8 dd8Var = (dd8) childAt;
                if (ke8Var.e) {
                    i2 = b0;
                }
                dd8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        ke8Var.n0(i3);
        ke8Var.t0.b();
        return b0;
    }

    @Override
    public final void F() {
        ke8 ke8Var = this.a;
        int childCount = ke8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ke8Var.L.getChildAt(i);
            if (childAt instanceof dd8) {
                ((dd8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        bs6 bs6Var = ke8Var.K;
        if (ke8Var.b.isEmpty()) {
            if (bs6Var != null) {
                if (i >= 0 && i < bs6Var.e.size()) {
                    ls6 ls6Var = (ls6) bs6Var.e.get(i);
                    ls6Var.s = pkcVar;
                    ke8Var.b0(-1, ls6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                ps6 ps6Var = (ps6) arrayList.get(i);
                ps6Var.s = pkcVar;
                ke8Var.b0(-1, ps6Var);
            } else {
                return;
            }
        }
        ke8Var.j0(i2, z);
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ke8 ke8Var = this.a;
        dd8 d0 = ke8Var.d0(i);
        if (d0 != null) {
            af0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            ii8 ii8Var = new ii8();
            ii8Var.b = iArr[0];
            ii8Var.c = iArr[1];
            ii8Var.d = ke8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            ii8Var.a = imageReceiver;
            ii8Var.e = imageReceiver.p();
            ii8Var.k = d0.getScale();
            d0.h(false);
            return ii8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.c;
        HashMap hashMap = ke8Var.b;
        if (obj instanceof ls6) {
            obj2 = Integer.valueOf(((ls6) obj).C);
        } else if (obj instanceof ps6) {
            obj2 = ((ps6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (ke8Var.e) {
                ke8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ke8 ke8Var = this.a;
        bs6 bs6Var = ke8Var.K;
        dd8 d0 = ke8Var.d0(i);
        if (d0 != null) {
            if (bs6Var != null) {
                af0 imageView = d0.getImageView();
                imageView.r();
                ls6 ls6Var = (ls6) bs6Var.e.get(i);
                String str = ls6Var.c;
                int i2 = ls6Var.C;
                if (str != null) {
                    imageView.p(str, null, xtb.R4);
                    return;
                } else if (ls6Var.I != null) {
                    imageView.s(ls6Var.J, ls6Var.K, true);
                    if (ls6Var.b && !ls6Var.d()) {
                        StringBuilder m = dn9.m(i2, "vthumb://", ":");
                        m.append(ls6Var.I);
                        imageView.p(m.toString(), null, xtb.R4);
                        return;
                    }
                    StringBuilder m2 = dn9.m(i2, "thumb://", ":");
                    m2.append(ls6Var.I);
                    imageView.p(m2.toString(), null, xtb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(xtb.R4);
                    return;
                }
            }
            d0.f((ps6) ke8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        ke8 ke8Var = this.a;
        int childCount = ke8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ke8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                dd8 dd8Var = (dd8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                bs6 bs6Var = ke8Var.K;
                if (bs6Var == null ? !(intValue < 0 || intValue >= ke8Var.f.size()) : !(intValue < 0 || intValue >= bs6Var.e.size())) {
                    if (intValue == i) {
                        dd8Var.h(true);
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
    public final gr5 k(int i) {
        dd8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        ke8 ke8Var = this.a;
        ke8Var.t0.s(0, true, true);
        ke8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        ke8 ke8Var = this.a;
        ArrayList arrayList = ke8Var.f;
        HashMap hashMap = ke8Var.b;
        bs6 bs6Var = ke8Var.K;
        if (bs6Var != null) {
            if (i >= 0 && i < bs6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ls6) bs6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((ps6) arrayList.get(i)).B)) {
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
