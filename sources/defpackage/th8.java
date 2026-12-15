package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class th8 extends rl8 {
    public final zh8 a;

    public th8(zh8 zh8Var) {
        this.a = zh8Var;
    }

    @Override
    public final int D(int i, xoc xocVar) {
        int c0;
        boolean z;
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        ArrayList arrayList2 = zh8Var.c;
        iu6 iu6Var = zh8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (iu6Var != null) {
            if (i >= 0 && i < iu6Var.e.size()) {
                tu6 tu6Var = (tu6) iu6Var.e.get(i);
                c0 = zh8Var.c0(-1, tu6Var);
                if (c0 == -1) {
                    tu6Var.s = xocVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(tu6Var.C));
                    z = true;
                } else {
                    tu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            xu6 xu6Var = (xu6) arrayList.get(i);
            c0 = zh8Var.c0(-1, xu6Var);
            if (c0 == -1) {
                xu6Var.s = xocVar;
                c0 = arrayList2.indexOf(xu6Var.B);
                z = true;
            } else {
                xu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = zh8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = zh8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                tg8 tg8Var = (tg8) childAt;
                if (zh8Var.e) {
                    i2 = c0;
                }
                tg8Var.d(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        zh8Var.o0(i3);
        zh8Var.t0.h();
        return c0;
    }

    @Override
    public final void F() {
        zh8 zh8Var = this.a;
        int childCount = zh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zh8Var.L.getChildAt(i);
            if (childAt instanceof tg8) {
                ((tg8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        iu6 iu6Var = zh8Var.K;
        if (zh8Var.b.isEmpty()) {
            if (iu6Var != null) {
                if (i >= 0 && i < iu6Var.e.size()) {
                    tu6 tu6Var = (tu6) iu6Var.e.get(i);
                    tu6Var.s = xocVar;
                    zh8Var.c0(-1, tu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                xu6 xu6Var = (xu6) arrayList.get(i);
                xu6Var.s = xocVar;
                zh8Var.c0(-1, xu6Var);
            } else {
                return;
            }
        }
        zh8Var.k0(i2, z);
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zh8 zh8Var = this.a;
        tg8 e0 = zh8Var.e0(i);
        if (e0 != null) {
            mf0 imageView = e0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            yl8 yl8Var = new yl8();
            yl8Var.b = iArr[0];
            yl8Var.c = iArr[1];
            yl8Var.d = zh8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            yl8Var.a = imageReceiver;
            yl8Var.e = imageReceiver.p();
            yl8Var.k = e0.getScale();
            e0.k(false);
            return yl8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.c;
        HashMap hashMap = zh8Var.b;
        if (obj instanceof tu6) {
            obj2 = Integer.valueOf(((tu6) obj).C);
        } else if (obj instanceof xu6) {
            obj2 = ((xu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (zh8Var.e) {
                zh8Var.n0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        zh8 zh8Var = this.a;
        iu6 iu6Var = zh8Var.K;
        tg8 e0 = zh8Var.e0(i);
        if (e0 != null) {
            if (iu6Var != null) {
                mf0 imageView = e0.getImageView();
                imageView.r();
                tu6 tu6Var = (tu6) iu6Var.e.get(i);
                String str = tu6Var.c;
                int i2 = tu6Var.C;
                if (str != null) {
                    imageView.p(str, null, cyb.L4);
                    return;
                } else if (tu6Var.I != null) {
                    imageView.s(tu6Var.J, tu6Var.K, true);
                    if (tu6Var.b && !tu6Var.d()) {
                        StringBuilder l = ps9.l(i2, "vthumb://", ":");
                        l.append(tu6Var.I);
                        imageView.p(l.toString(), null, cyb.L4);
                        return;
                    }
                    StringBuilder l2 = ps9.l(i2, "thumb://", ":");
                    l2.append(tu6Var.I);
                    imageView.p(l2.toString(), null, cyb.L4);
                    return;
                } else {
                    imageView.setImageDrawable(cyb.L4);
                    return;
                }
            }
            e0.h((xu6) zh8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        zh8 zh8Var = this.a;
        int childCount = zh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                tg8 tg8Var = (tg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                iu6 iu6Var = zh8Var.K;
                if (iu6Var == null ? !(intValue < 0 || intValue >= zh8Var.f.size()) : !(intValue < 0 || intValue >= iu6Var.e.size())) {
                    if (intValue == i) {
                        tg8Var.k(true);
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
    public final vt5 k(int i) {
        tg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        zh8 zh8Var = this.a;
        zh8Var.t0.l(0, true, true);
        zh8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        zh8 zh8Var = this.a;
        ArrayList arrayList = zh8Var.f;
        HashMap hashMap = zh8Var.b;
        iu6 iu6Var = zh8Var.K;
        if (iu6Var != null) {
            if (i >= 0 && i < iu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((tu6) iu6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((xu6) arrayList.get(i)).B)) {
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
