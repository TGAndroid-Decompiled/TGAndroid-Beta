package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qh8 extends ol8 {
    public final wh8 a;

    public qh8(wh8 wh8Var) {
        this.a = wh8Var;
    }

    @Override
    public final int D(int i, qoc qocVar) {
        int c0;
        boolean z;
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        ArrayList arrayList2 = wh8Var.c;
        gu6 gu6Var = wh8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (gu6Var != null) {
            if (i >= 0 && i < gu6Var.e.size()) {
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                c0 = wh8Var.c0(-1, qu6Var);
                if (c0 == -1) {
                    qu6Var.s = qocVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(qu6Var.C));
                    z = true;
                } else {
                    qu6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            uu6 uu6Var = (uu6) arrayList.get(i);
            c0 = wh8Var.c0(-1, uu6Var);
            if (c0 == -1) {
                uu6Var.s = qocVar;
                c0 = arrayList2.indexOf(uu6Var.B);
                z = true;
            } else {
                uu6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = wh8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = wh8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                qg8 qg8Var = (qg8) childAt;
                if (wh8Var.e) {
                    i2 = c0;
                }
                qg8Var.d(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        wh8Var.o0(i3);
        wh8Var.t0.h();
        return c0;
    }

    @Override
    public final void F() {
        wh8 wh8Var = this.a;
        int childCount = wh8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wh8Var.L.getChildAt(i);
            if (childAt instanceof qg8) {
                ((qg8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        gu6 gu6Var = wh8Var.K;
        if (wh8Var.b.isEmpty()) {
            if (gu6Var != null) {
                if (i >= 0 && i < gu6Var.e.size()) {
                    qu6 qu6Var = (qu6) gu6Var.e.get(i);
                    qu6Var.s = qocVar;
                    wh8Var.c0(-1, qu6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                uu6 uu6Var = (uu6) arrayList.get(i);
                uu6Var.s = qocVar;
                wh8Var.c0(-1, uu6Var);
            } else {
                return;
            }
        }
        wh8Var.k0(i2, z);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wh8 wh8Var = this.a;
        qg8 e0 = wh8Var.e0(i);
        if (e0 != null) {
            mf0 imageView = e0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            vl8 vl8Var = new vl8();
            vl8Var.b = iArr[0];
            vl8Var.c = iArr[1];
            vl8Var.d = wh8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            vl8Var.a = imageReceiver;
            vl8Var.e = imageReceiver.p();
            vl8Var.k = e0.getScale();
            e0.k(false);
            return vl8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.c;
        HashMap hashMap = wh8Var.b;
        if (obj instanceof qu6) {
            obj2 = Integer.valueOf(((qu6) obj).C);
        } else if (obj instanceof uu6) {
            obj2 = ((uu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (wh8Var.e) {
                wh8Var.n0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        wh8 wh8Var = this.a;
        gu6 gu6Var = wh8Var.K;
        qg8 e0 = wh8Var.e0(i);
        if (e0 != null) {
            if (gu6Var != null) {
                mf0 imageView = e0.getImageView();
                imageView.r();
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                String str = qu6Var.c;
                int i2 = qu6Var.C;
                if (str != null) {
                    imageView.p(str, null, vxb.L4);
                    return;
                } else if (qu6Var.I != null) {
                    imageView.s(qu6Var.J, qu6Var.K, true);
                    if (qu6Var.b && !qu6Var.d()) {
                        StringBuilder l = ms9.l(i2, "vthumb://", ":");
                        l.append(qu6Var.I);
                        imageView.p(l.toString(), null, vxb.L4);
                        return;
                    }
                    StringBuilder l2 = ms9.l(i2, "thumb://", ":");
                    l2.append(qu6Var.I);
                    imageView.p(l2.toString(), null, vxb.L4);
                    return;
                } else {
                    imageView.setImageDrawable(vxb.L4);
                    return;
                }
            }
            e0.h((uu6) wh8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        wh8 wh8Var = this.a;
        int childCount = wh8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wh8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                qg8 qg8Var = (qg8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                gu6 gu6Var = wh8Var.K;
                if (gu6Var == null ? !(intValue < 0 || intValue >= wh8Var.f.size()) : !(intValue < 0 || intValue >= gu6Var.e.size())) {
                    if (intValue == i) {
                        qg8Var.k(true);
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
    public final tt5 k(int i) {
        qg8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        wh8 wh8Var = this.a;
        wh8Var.t0.l(0, true, true);
        wh8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        wh8 wh8Var = this.a;
        ArrayList arrayList = wh8Var.f;
        HashMap hashMap = wh8Var.b;
        gu6 gu6Var = wh8Var.K;
        if (gu6Var != null) {
            if (i >= 0 && i < gu6Var.e.size() && hashMap.containsKey(Integer.valueOf(((qu6) gu6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((uu6) arrayList.get(i)).B)) {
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
