package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kd8 extends hh8 {
    public final qd8 a;

    public kd8(qd8 qd8Var) {
        this.a = qd8Var;
    }

    @Override
    public final int D(int i, pjc pjcVar) {
        int a0;
        boolean z;
        qd8 qd8Var = this.a;
        ArrayList arrayList = qd8Var.f;
        ArrayList arrayList2 = qd8Var.c;
        hr6 hr6Var = qd8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (hr6Var != null) {
            if (i >= 0 && i < hr6Var.e.size()) {
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                a0 = qd8Var.a0(-1, rr6Var);
                if (a0 == -1) {
                    rr6Var.s = pjcVar;
                    a0 = arrayList2.indexOf(Integer.valueOf(rr6Var.C));
                    z = true;
                } else {
                    rr6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            vr6 vr6Var = (vr6) arrayList.get(i);
            a0 = qd8Var.a0(-1, vr6Var);
            if (a0 == -1) {
                vr6Var.s = pjcVar;
                a0 = arrayList2.indexOf(vr6Var.B);
                z = true;
            } else {
                vr6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = qd8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = qd8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                jc8 jc8Var = (jc8) childAt;
                if (qd8Var.e) {
                    i2 = a0;
                }
                jc8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        qd8Var.m0(i3);
        qd8Var.t0.b();
        return a0;
    }

    @Override
    public final void F() {
        qd8 qd8Var = this.a;
        int childCount = qd8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qd8Var.L.getChildAt(i);
            if (childAt instanceof jc8) {
                ((jc8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        qd8 qd8Var = this.a;
        ArrayList arrayList = qd8Var.f;
        hr6 hr6Var = qd8Var.K;
        if (qd8Var.b.isEmpty()) {
            if (hr6Var != null) {
                if (i >= 0 && i < hr6Var.e.size()) {
                    rr6 rr6Var = (rr6) hr6Var.e.get(i);
                    rr6Var.s = pjcVar;
                    qd8Var.a0(-1, rr6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                vr6 vr6Var = (vr6) arrayList.get(i);
                vr6Var.s = pjcVar;
                qd8Var.a0(-1, vr6Var);
            } else {
                return;
            }
        }
        qd8Var.i0(i2, z);
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qd8 qd8Var = this.a;
        jc8 c0 = qd8Var.c0(i);
        if (c0 != null) {
            ne0 imageView = c0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            oh8 oh8Var = new oh8();
            oh8Var.b = iArr[0];
            oh8Var.c = iArr[1];
            oh8Var.d = qd8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            oh8Var.a = imageReceiver;
            oh8Var.e = imageReceiver.p();
            oh8Var.k = c0.getScale();
            c0.h(false);
            return oh8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        qd8 qd8Var = this.a;
        ArrayList arrayList = qd8Var.c;
        HashMap hashMap = qd8Var.b;
        if (obj instanceof rr6) {
            obj2 = Integer.valueOf(((rr6) obj).C);
        } else if (obj instanceof vr6) {
            obj2 = ((vr6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (qd8Var.e) {
                qd8Var.l0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        qd8 qd8Var = this.a;
        hr6 hr6Var = qd8Var.K;
        jc8 c0 = qd8Var.c0(i);
        if (c0 != null) {
            if (hr6Var != null) {
                ne0 imageView = c0.getImageView();
                imageView.r();
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                String str = rr6Var.c;
                int i2 = rr6Var.C;
                if (str != null) {
                    imageView.p(str, null, zsb.R4);
                    return;
                } else if (rr6Var.I != null) {
                    imageView.s(rr6Var.J, rr6Var.K, true);
                    if (rr6Var.b && !rr6Var.d()) {
                        StringBuilder l = jm9.l(i2, "vthumb://", ":");
                        l.append(rr6Var.I);
                        imageView.p(l.toString(), null, zsb.R4);
                        return;
                    }
                    StringBuilder l2 = jm9.l(i2, "thumb://", ":");
                    l2.append(rr6Var.I);
                    imageView.p(l2.toString(), null, zsb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(zsb.R4);
                    return;
                }
            }
            c0.f((vr6) qd8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        qd8 qd8Var = this.a;
        int childCount = qd8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = qd8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                jc8 jc8Var = (jc8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                hr6 hr6Var = qd8Var.K;
                if (hr6Var == null ? !(intValue < 0 || intValue >= qd8Var.f.size()) : !(intValue < 0 || intValue >= hr6Var.e.size())) {
                    if (intValue == i) {
                        jc8Var.h(true);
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
    public final lq5 k(int i) {
        jc8 c0 = this.a.c0(i);
        if (c0 != null) {
            return c0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        qd8 qd8Var = this.a;
        qd8Var.t0.s(0, true, true);
        qd8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        qd8 qd8Var = this.a;
        ArrayList arrayList = qd8Var.f;
        HashMap hashMap = qd8Var.b;
        hr6 hr6Var = qd8Var.K;
        if (hr6Var != null) {
            if (i >= 0 && i < hr6Var.e.size() && hashMap.containsKey(Integer.valueOf(((rr6) hr6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((vr6) arrayList.get(i)).B)) {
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
