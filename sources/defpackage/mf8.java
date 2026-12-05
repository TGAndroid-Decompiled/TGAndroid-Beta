package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mf8 extends ij8 {
    public final sf8 a;

    public mf8(sf8 sf8Var) {
        this.a = sf8Var;
    }

    @Override
    public final int D(int i, emc emcVar) {
        int b0;
        boolean z;
        sf8 sf8Var = this.a;
        ArrayList arrayList = sf8Var.f;
        ArrayList arrayList2 = sf8Var.c;
        ms6 ms6Var = sf8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (ms6Var != null) {
            if (i >= 0 && i < ms6Var.e.size()) {
                ws6 ws6Var = (ws6) ms6Var.e.get(i);
                b0 = sf8Var.b0(-1, ws6Var);
                if (b0 == -1) {
                    ws6Var.s = emcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(ws6Var.C));
                    z = true;
                } else {
                    ws6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            at6 at6Var = (at6) arrayList.get(i);
            b0 = sf8Var.b0(-1, at6Var);
            if (b0 == -1) {
                at6Var.s = emcVar;
                b0 = arrayList2.indexOf(at6Var.B);
                z = true;
            } else {
                at6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = sf8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = sf8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                le8 le8Var = (le8) childAt;
                if (sf8Var.e) {
                    i2 = b0;
                }
                le8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        sf8Var.n0(i3);
        sf8Var.t0.h();
        return b0;
    }

    @Override
    public final void F() {
        sf8 sf8Var = this.a;
        int childCount = sf8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sf8Var.L.getChildAt(i);
            if (childAt instanceof le8) {
                ((le8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        sf8 sf8Var = this.a;
        ArrayList arrayList = sf8Var.f;
        ms6 ms6Var = sf8Var.K;
        if (sf8Var.b.isEmpty()) {
            if (ms6Var != null) {
                if (i >= 0 && i < ms6Var.e.size()) {
                    ws6 ws6Var = (ws6) ms6Var.e.get(i);
                    ws6Var.s = emcVar;
                    sf8Var.b0(-1, ws6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                at6 at6Var = (at6) arrayList.get(i);
                at6Var.s = emcVar;
                sf8Var.b0(-1, at6Var);
            } else {
                return;
            }
        }
        sf8Var.j0(i2, z);
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sf8 sf8Var = this.a;
        le8 d0 = sf8Var.d0(i);
        if (d0 != null) {
            bf0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            pj8 pj8Var = new pj8();
            pj8Var.b = iArr[0];
            pj8Var.c = iArr[1];
            pj8Var.d = sf8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            pj8Var.a = imageReceiver;
            pj8Var.e = imageReceiver.p();
            pj8Var.k = d0.getScale();
            d0.h(false);
            return pj8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        sf8 sf8Var = this.a;
        ArrayList arrayList = sf8Var.c;
        HashMap hashMap = sf8Var.b;
        if (obj instanceof ws6) {
            obj2 = Integer.valueOf(((ws6) obj).C);
        } else if (obj instanceof at6) {
            obj2 = ((at6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (sf8Var.e) {
                sf8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        sf8 sf8Var = this.a;
        ms6 ms6Var = sf8Var.K;
        le8 d0 = sf8Var.d0(i);
        if (d0 != null) {
            if (ms6Var != null) {
                bf0 imageView = d0.getImageView();
                imageView.r();
                ws6 ws6Var = (ws6) ms6Var.e.get(i);
                String str = ws6Var.c;
                int i2 = ws6Var.C;
                if (str != null) {
                    imageView.p(str, null, lvb.R4);
                    return;
                } else if (ws6Var.I != null) {
                    imageView.s(ws6Var.J, ws6Var.K, true);
                    if (ws6Var.b && !ws6Var.d()) {
                        StringBuilder l = io9.l(i2, "vthumb://", ":");
                        l.append(ws6Var.I);
                        imageView.p(l.toString(), null, lvb.R4);
                        return;
                    }
                    StringBuilder l2 = io9.l(i2, "thumb://", ":");
                    l2.append(ws6Var.I);
                    imageView.p(l2.toString(), null, lvb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(lvb.R4);
                    return;
                }
            }
            d0.f((at6) sf8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        sf8 sf8Var = this.a;
        int childCount = sf8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = sf8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                le8 le8Var = (le8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ms6 ms6Var = sf8Var.K;
                if (ms6Var == null ? !(intValue < 0 || intValue >= sf8Var.f.size()) : !(intValue < 0 || intValue >= ms6Var.e.size())) {
                    if (intValue == i) {
                        le8Var.h(true);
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
    public final or5 k(int i) {
        le8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        sf8 sf8Var = this.a;
        sf8Var.t0.r(0, true, true);
        sf8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        sf8 sf8Var = this.a;
        ArrayList arrayList = sf8Var.f;
        HashMap hashMap = sf8Var.b;
        ms6 ms6Var = sf8Var.K;
        if (ms6Var != null) {
            if (i >= 0 && i < ms6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ws6) ms6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((at6) arrayList.get(i)).B)) {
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
