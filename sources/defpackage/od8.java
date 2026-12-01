package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class od8 extends lh8 {
    public final ud8 a;

    public od8(ud8 ud8Var) {
        this.a = ud8Var;
    }

    @Override
    public final int D(int i, vjc vjcVar) {
        int b0;
        boolean z;
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        ArrayList arrayList2 = ud8Var.c;
        hr6 hr6Var = ud8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (hr6Var != null) {
            if (i >= 0 && i < hr6Var.e.size()) {
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                b0 = ud8Var.b0(-1, rr6Var);
                if (b0 == -1) {
                    rr6Var.s = vjcVar;
                    b0 = arrayList2.indexOf(Integer.valueOf(rr6Var.C));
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
            b0 = ud8Var.b0(-1, vr6Var);
            if (b0 == -1) {
                vr6Var.s = vjcVar;
                b0 = arrayList2.indexOf(vr6Var.B);
                z = true;
            } else {
                vr6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ud8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = ud8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                nc8 nc8Var = (nc8) childAt;
                if (ud8Var.e) {
                    i2 = b0;
                }
                nc8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        ud8Var.n0(i3);
        ud8Var.t0.b();
        return b0;
    }

    @Override
    public final void F() {
        ud8 ud8Var = this.a;
        int childCount = ud8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ud8Var.L.getChildAt(i);
            if (childAt instanceof nc8) {
                ((nc8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        hr6 hr6Var = ud8Var.K;
        if (ud8Var.b.isEmpty()) {
            if (hr6Var != null) {
                if (i >= 0 && i < hr6Var.e.size()) {
                    rr6 rr6Var = (rr6) hr6Var.e.get(i);
                    rr6Var.s = vjcVar;
                    ud8Var.b0(-1, rr6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                vr6 vr6Var = (vr6) arrayList.get(i);
                vr6Var.s = vjcVar;
                ud8Var.b0(-1, vr6Var);
            } else {
                return;
            }
        }
        ud8Var.j0(i2, z);
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ud8 ud8Var = this.a;
        nc8 d0 = ud8Var.d0(i);
        if (d0 != null) {
            ne0 imageView = d0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            sh8 sh8Var = new sh8();
            sh8Var.b = iArr[0];
            sh8Var.c = iArr[1];
            sh8Var.d = ud8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            sh8Var.a = imageReceiver;
            sh8Var.e = imageReceiver.p();
            sh8Var.k = d0.getScale();
            d0.h(false);
            return sh8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.c;
        HashMap hashMap = ud8Var.b;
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
            if (ud8Var.e) {
                ud8Var.m0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ud8 ud8Var = this.a;
        hr6 hr6Var = ud8Var.K;
        nc8 d0 = ud8Var.d0(i);
        if (d0 != null) {
            if (hr6Var != null) {
                ne0 imageView = d0.getImageView();
                imageView.r();
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                String str = rr6Var.c;
                int i2 = rr6Var.C;
                if (str != null) {
                    imageView.p(str, null, etb.R4);
                    return;
                } else if (rr6Var.I != null) {
                    imageView.s(rr6Var.J, rr6Var.K, true);
                    if (rr6Var.b && !rr6Var.d()) {
                        StringBuilder l = nm9.l(i2, "vthumb://", ":");
                        l.append(rr6Var.I);
                        imageView.p(l.toString(), null, etb.R4);
                        return;
                    }
                    StringBuilder l2 = nm9.l(i2, "thumb://", ":");
                    l2.append(rr6Var.I);
                    imageView.p(l2.toString(), null, etb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(etb.R4);
                    return;
                }
            }
            d0.f((vr6) ud8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        ud8 ud8Var = this.a;
        int childCount = ud8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ud8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                nc8 nc8Var = (nc8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                hr6 hr6Var = ud8Var.K;
                if (hr6Var == null ? !(intValue < 0 || intValue >= ud8Var.f.size()) : !(intValue < 0 || intValue >= hr6Var.e.size())) {
                    if (intValue == i) {
                        nc8Var.h(true);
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
        nc8 d0 = this.a.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        ud8 ud8Var = this.a;
        ud8Var.t0.s(0, true, true);
        ud8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        ud8 ud8Var = this.a;
        ArrayList arrayList = ud8Var.f;
        HashMap hashMap = ud8Var.b;
        hr6 hr6Var = ud8Var.K;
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
