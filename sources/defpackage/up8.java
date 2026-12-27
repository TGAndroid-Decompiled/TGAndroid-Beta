package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class up8 extends st8 {
    public final bq8 a;

    public up8(bq8 bq8Var) {
        this.a = bq8Var;
    }

    @Override
    public final int D(int i, sje sjeVar) {
        int j0;
        boolean z;
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        ArrayList arrayList2 = bq8Var.c;
        j17 j17Var = bq8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (j17Var != null) {
            if (i >= 0 && i < j17Var.e.size()) {
                t17 t17Var = (t17) j17Var.e.get(i);
                j0 = bq8Var.j0(-1, t17Var);
                if (j0 == -1) {
                    t17Var.s = sjeVar;
                    j0 = arrayList2.indexOf(Integer.valueOf(t17Var.C));
                    z = true;
                } else {
                    t17Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            x17 x17Var = (x17) arrayList.get(i);
            j0 = bq8Var.j0(-1, x17Var);
            if (j0 == -1) {
                x17Var.s = sjeVar;
                j0 = arrayList2.indexOf(x17Var.B);
                z = true;
            } else {
                x17Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = bq8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = bq8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                uo8 uo8Var = (uo8) childAt;
                if (bq8Var.e) {
                    i2 = j0;
                }
                uo8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        bq8Var.v0(i3);
        bq8Var.w0.u();
        return j0;
    }

    @Override
    public final void F() {
        bq8 bq8Var = this.a;
        int childCount = bq8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bq8Var.O.getChildAt(i);
            if (childAt instanceof uo8) {
                ((uo8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        j17 j17Var = bq8Var.N;
        if (bq8Var.b.isEmpty()) {
            if (j17Var != null) {
                if (i >= 0 && i < j17Var.e.size()) {
                    t17 t17Var = (t17) j17Var.e.get(i);
                    t17Var.s = sjeVar;
                    bq8Var.j0(-1, t17Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                x17 x17Var = (x17) arrayList.get(i);
                x17Var.s = sjeVar;
                bq8Var.j0(-1, x17Var);
            } else {
                return;
            }
        }
        bq8Var.r0(i2, z);
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bq8 bq8Var = this.a;
        uo8 l0 = bq8Var.l0(i);
        if (l0 != null) {
            vg0 imageView = l0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            zt8 zt8Var = new zt8();
            zt8Var.b = iArr[0];
            zt8Var.c = iArr[1];
            zt8Var.d = bq8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            zt8Var.a = imageReceiver;
            zt8Var.e = imageReceiver.o();
            zt8Var.k = l0.getScale();
            l0.k(false);
            return zt8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.c;
        HashMap hashMap = bq8Var.b;
        if (obj instanceof t17) {
            obj2 = Integer.valueOf(((t17) obj).C);
        } else if (obj instanceof x17) {
            obj2 = ((x17) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (bq8Var.e) {
                bq8Var.u0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        bq8 bq8Var = this.a;
        j17 j17Var = bq8Var.N;
        uo8 l0 = bq8Var.l0(i);
        if (l0 != null) {
            if (j17Var != null) {
                vg0 imageView = l0.getImageView();
                imageView.r();
                t17 t17Var = (t17) j17Var.e.get(i);
                String str = t17Var.c;
                int i2 = t17Var.C;
                if (str != null) {
                    imageView.p(str, null, ord.L4);
                    return;
                } else if (t17Var.I != null) {
                    imageView.s(t17Var.J, t17Var.K, true);
                    if (t17Var.b && !t17Var.d()) {
                        StringBuilder l = ayb.l(i2, "vthumb://", ":");
                        l.append(t17Var.I);
                        imageView.p(l.toString(), null, ord.L4);
                        return;
                    }
                    StringBuilder l2 = ayb.l(i2, "thumb://", ":");
                    l2.append(t17Var.I);
                    imageView.p(l2.toString(), null, ord.L4);
                    return;
                } else {
                    imageView.setImageDrawable(ord.L4);
                    return;
                }
            }
            l0.i((x17) bq8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        bq8 bq8Var = this.a;
        int childCount = bq8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bq8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                uo8 uo8Var = (uo8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                j17 j17Var = bq8Var.N;
                if (j17Var == null ? !(intValue < 0 || intValue >= bq8Var.f.size()) : !(intValue < 0 || intValue >= j17Var.e.size())) {
                    if (intValue == i) {
                        uo8Var.k(true);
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
    public final qz5 k(int i) {
        uo8 l0 = this.a.l0(i);
        if (l0 != null) {
            return l0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        bq8 bq8Var = this.a;
        bq8Var.w0.U(0, true, true);
        bq8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        bq8 bq8Var = this.a;
        ArrayList arrayList = bq8Var.f;
        HashMap hashMap = bq8Var.b;
        j17 j17Var = bq8Var.N;
        if (j17Var != null) {
            if (i >= 0 && i < j17Var.e.size() && hashMap.containsKey(Integer.valueOf(((t17) j17Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((x17) arrayList.get(i)).B)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean y() {
        return this.a.I;
    }
}
