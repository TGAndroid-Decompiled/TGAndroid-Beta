package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uh8 extends sl8 {
    public final ai8 a;

    public uh8(ai8 ai8Var) {
        this.a = ai8Var;
    }

    @Override
    public final int D(int i, zoc zocVar) {
        int c0;
        boolean z;
        ai8 ai8Var = this.a;
        ArrayList arrayList = ai8Var.f;
        ArrayList arrayList2 = ai8Var.c;
        ju6 ju6Var = ai8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (ju6Var != null) {
            if (i >= 0 && i < ju6Var.e.size()) {
                uu6 uu6Var = (uu6) ju6Var.e.get(i);
                c0 = ai8Var.c0(-1, uu6Var);
                if (c0 == -1) {
                    uu6Var.s = zocVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(uu6Var.C));
                    z = true;
                } else {
                    uu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            yu6 yu6Var = (yu6) arrayList.get(i);
            c0 = ai8Var.c0(-1, yu6Var);
            if (c0 == -1) {
                yu6Var.s = zocVar;
                c0 = arrayList2.indexOf(yu6Var.B);
                z = true;
            } else {
                yu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = ai8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = ai8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ug8 ug8Var = (ug8) childAt;
                if (ai8Var.e) {
                    i2 = c0;
                }
                ug8Var.d(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        ai8Var.o0(i3);
        ai8Var.t0.h();
        return c0;
    }

    @Override
    public final void F() {
        ai8 ai8Var = this.a;
        int childCount = ai8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ai8Var.L.getChildAt(i);
            if (childAt instanceof ug8) {
                ((ug8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        ai8 ai8Var = this.a;
        ArrayList arrayList = ai8Var.f;
        ju6 ju6Var = ai8Var.K;
        if (ai8Var.b.isEmpty()) {
            if (ju6Var != null) {
                if (i >= 0 && i < ju6Var.e.size()) {
                    uu6 uu6Var = (uu6) ju6Var.e.get(i);
                    uu6Var.s = zocVar;
                    ai8Var.c0(-1, uu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                yu6 yu6Var = (yu6) arrayList.get(i);
                yu6Var.s = zocVar;
                ai8Var.c0(-1, yu6Var);
            } else {
                return;
            }
        }
        ai8Var.k0(i2, z);
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ai8 ai8Var = this.a;
        ug8 e0 = ai8Var.e0(i);
        if (e0 != null) {
            mf0 imageView = e0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            zl8 zl8Var = new zl8();
            zl8Var.b = iArr[0];
            zl8Var.c = iArr[1];
            zl8Var.d = ai8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            zl8Var.a = imageReceiver;
            zl8Var.e = imageReceiver.p();
            zl8Var.k = e0.getScale();
            e0.k(false);
            return zl8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        ai8 ai8Var = this.a;
        ArrayList arrayList = ai8Var.c;
        HashMap hashMap = ai8Var.b;
        if (obj instanceof uu6) {
            obj2 = Integer.valueOf(((uu6) obj).C);
        } else if (obj instanceof yu6) {
            obj2 = ((yu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (ai8Var.e) {
                ai8Var.n0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ai8 ai8Var = this.a;
        ju6 ju6Var = ai8Var.K;
        ug8 e0 = ai8Var.e0(i);
        if (e0 != null) {
            if (ju6Var != null) {
                mf0 imageView = e0.getImageView();
                imageView.r();
                uu6 uu6Var = (uu6) ju6Var.e.get(i);
                String str = uu6Var.c;
                int i2 = uu6Var.C;
                if (str != null) {
                    imageView.p(str, null, eyb.L4);
                    return;
                } else if (uu6Var.I != null) {
                    imageView.s(uu6Var.J, uu6Var.K, true);
                    if (uu6Var.b && !uu6Var.d()) {
                        StringBuilder l = qs9.l(i2, "vthumb://", ":");
                        l.append(uu6Var.I);
                        imageView.p(l.toString(), null, eyb.L4);
                        return;
                    }
                    StringBuilder l2 = qs9.l(i2, "thumb://", ":");
                    l2.append(uu6Var.I);
                    imageView.p(l2.toString(), null, eyb.L4);
                    return;
                } else {
                    imageView.setImageDrawable(eyb.L4);
                    return;
                }
            }
            e0.h((yu6) ai8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        ai8 ai8Var = this.a;
        int childCount = ai8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ai8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                ug8 ug8Var = (ug8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ju6 ju6Var = ai8Var.K;
                if (ju6Var == null ? !(intValue < 0 || intValue >= ai8Var.f.size()) : !(intValue < 0 || intValue >= ju6Var.e.size())) {
                    if (intValue == i) {
                        ug8Var.k(true);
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
    public final wt5 k(int i) {
        ug8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        ai8 ai8Var = this.a;
        ai8Var.t0.l(0, true, true);
        ai8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        ai8 ai8Var = this.a;
        ArrayList arrayList = ai8Var.f;
        HashMap hashMap = ai8Var.b;
        ju6 ju6Var = ai8Var.K;
        if (ju6Var != null) {
            if (i >= 0 && i < ju6Var.e.size() && hashMap.containsKey(Integer.valueOf(((uu6) ju6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((yu6) arrayList.get(i)).B)) {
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
