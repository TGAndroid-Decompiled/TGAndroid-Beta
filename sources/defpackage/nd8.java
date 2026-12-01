package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class nd8 extends kh8 {
    public final td8 a;

    public nd8(td8 td8Var) {
        this.a = td8Var;
    }

    @Override
    public final int D(int i, sjc sjcVar) {
        int a0;
        boolean z;
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        ArrayList arrayList2 = td8Var.c;
        ir6 ir6Var = td8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (ir6Var != null) {
            if (i >= 0 && i < ir6Var.e.size()) {
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                a0 = td8Var.a0(-1, sr6Var);
                if (a0 == -1) {
                    sr6Var.s = sjcVar;
                    a0 = arrayList2.indexOf(Integer.valueOf(sr6Var.C));
                    z = true;
                } else {
                    sr6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            wr6 wr6Var = (wr6) arrayList.get(i);
            a0 = td8Var.a0(-1, wr6Var);
            if (a0 == -1) {
                wr6Var.s = sjcVar;
                a0 = arrayList2.indexOf(wr6Var.B);
                z = true;
            } else {
                wr6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = td8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = td8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                mc8 mc8Var = (mc8) childAt;
                if (td8Var.e) {
                    i2 = a0;
                }
                mc8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        td8Var.m0(i3);
        td8Var.t0.b();
        return a0;
    }

    @Override
    public final void F() {
        td8 td8Var = this.a;
        int childCount = td8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = td8Var.L.getChildAt(i);
            if (childAt instanceof mc8) {
                ((mc8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        ir6 ir6Var = td8Var.K;
        if (td8Var.b.isEmpty()) {
            if (ir6Var != null) {
                if (i >= 0 && i < ir6Var.e.size()) {
                    sr6 sr6Var = (sr6) ir6Var.e.get(i);
                    sr6Var.s = sjcVar;
                    td8Var.a0(-1, sr6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                wr6 wr6Var = (wr6) arrayList.get(i);
                wr6Var.s = sjcVar;
                td8Var.a0(-1, wr6Var);
            } else {
                return;
            }
        }
        td8Var.i0(i2, z);
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        td8 td8Var = this.a;
        mc8 c0 = td8Var.c0(i);
        if (c0 != null) {
            ne0 imageView = c0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            rh8 rh8Var = new rh8();
            rh8Var.b = iArr[0];
            rh8Var.c = iArr[1];
            rh8Var.d = td8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            rh8Var.a = imageReceiver;
            rh8Var.e = imageReceiver.p();
            rh8Var.k = c0.getScale();
            c0.h(false);
            return rh8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.c;
        HashMap hashMap = td8Var.b;
        if (obj instanceof sr6) {
            obj2 = Integer.valueOf(((sr6) obj).C);
        } else if (obj instanceof wr6) {
            obj2 = ((wr6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (td8Var.e) {
                td8Var.l0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        td8 td8Var = this.a;
        ir6 ir6Var = td8Var.K;
        mc8 c0 = td8Var.c0(i);
        if (c0 != null) {
            if (ir6Var != null) {
                ne0 imageView = c0.getImageView();
                imageView.r();
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                String str = sr6Var.c;
                int i2 = sr6Var.C;
                if (str != null) {
                    imageView.p(str, null, ctb.R4);
                    return;
                } else if (sr6Var.I != null) {
                    imageView.s(sr6Var.J, sr6Var.K, true);
                    if (sr6Var.b && !sr6Var.d()) {
                        StringBuilder l = mm9.l(i2, "vthumb://", ":");
                        l.append(sr6Var.I);
                        imageView.p(l.toString(), null, ctb.R4);
                        return;
                    }
                    StringBuilder l2 = mm9.l(i2, "thumb://", ":");
                    l2.append(sr6Var.I);
                    imageView.p(l2.toString(), null, ctb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(ctb.R4);
                    return;
                }
            }
            c0.f((wr6) td8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        td8 td8Var = this.a;
        int childCount = td8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = td8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                mc8 mc8Var = (mc8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ir6 ir6Var = td8Var.K;
                if (ir6Var == null ? !(intValue < 0 || intValue >= td8Var.f.size()) : !(intValue < 0 || intValue >= ir6Var.e.size())) {
                    if (intValue == i) {
                        mc8Var.h(true);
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
    public final mq5 k(int i) {
        mc8 c0 = this.a.c0(i);
        if (c0 != null) {
            return c0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        td8 td8Var = this.a;
        td8Var.t0.s(0, true, true);
        td8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        td8 td8Var = this.a;
        ArrayList arrayList = td8Var.f;
        HashMap hashMap = td8Var.b;
        ir6 ir6Var = td8Var.K;
        if (ir6Var != null) {
            if (i >= 0 && i < ir6Var.e.size() && hashMap.containsKey(Integer.valueOf(((sr6) ir6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((wr6) arrayList.get(i)).B)) {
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
