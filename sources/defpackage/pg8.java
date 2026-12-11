package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pg8 extends nk8 {
    public final vg8 a;

    public pg8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final int D(int i, wmc wmcVar) {
        int c0;
        boolean z;
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        ArrayList arrayList2 = vg8Var.c;
        lt6 lt6Var = vg8Var.K;
        int i2 = -1;
        int i3 = 1;
        if (lt6Var != null) {
            if (i >= 0 && i < lt6Var.e.size()) {
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                c0 = vg8Var.c0(-1, vt6Var);
                if (c0 == -1) {
                    vt6Var.s = wmcVar;
                    c0 = arrayList2.indexOf(Integer.valueOf(vt6Var.C));
                    z = true;
                } else {
                    vt6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            zt6 zt6Var = (zt6) arrayList.get(i);
            c0 = vg8Var.c0(-1, zt6Var);
            if (c0 == -1) {
                zt6Var.s = wmcVar;
                c0 = arrayList2.indexOf(zt6Var.B);
                z = true;
            } else {
                zt6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = vg8Var.L.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = vg8Var.L.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                of8 of8Var = (of8) childAt;
                if (vg8Var.e) {
                    i2 = c0;
                }
                of8Var.c(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        vg8Var.o0(i3);
        vg8Var.t0.g();
        return c0;
    }

    @Override
    public final void F() {
        vg8 vg8Var = this.a;
        int childCount = vg8Var.L.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vg8Var.L.getChildAt(i);
            if (childAt instanceof of8) {
                ((of8) childAt).h(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        lt6 lt6Var = vg8Var.K;
        if (vg8Var.b.isEmpty()) {
            if (lt6Var != null) {
                if (i >= 0 && i < lt6Var.e.size()) {
                    vt6 vt6Var = (vt6) lt6Var.e.get(i);
                    vt6Var.s = wmcVar;
                    vg8Var.c0(-1, vt6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                zt6 zt6Var = (zt6) arrayList.get(i);
                zt6Var.s = wmcVar;
                vg8Var.c0(-1, zt6Var);
            } else {
                return;
            }
        }
        vg8Var.k0(i2, z);
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg8 vg8Var = this.a;
        of8 e0 = vg8Var.e0(i);
        if (e0 != null) {
            lf0 imageView = e0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            vk8 vk8Var = new vk8();
            vk8Var.b = iArr[0];
            vk8Var.c = iArr[1];
            vk8Var.d = vg8Var.L;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            vk8Var.a = imageReceiver;
            vk8Var.e = imageReceiver.p();
            vk8Var.k = e0.getScale();
            e0.h(false);
            return vk8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.c;
        HashMap hashMap = vg8Var.b;
        if (obj instanceof vt6) {
            obj2 = Integer.valueOf(((vt6) obj).C);
        } else if (obj instanceof zt6) {
            obj2 = ((zt6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (vg8Var.e) {
                vg8Var.n0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        vg8 vg8Var = this.a;
        lt6 lt6Var = vg8Var.K;
        of8 e0 = vg8Var.e0(i);
        if (e0 != null) {
            if (lt6Var != null) {
                lf0 imageView = e0.getImageView();
                imageView.r();
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                String str = vt6Var.c;
                int i2 = vt6Var.C;
                if (str != null) {
                    imageView.p(str, null, jwb.R4);
                    return;
                } else if (vt6Var.I != null) {
                    imageView.s(vt6Var.J, vt6Var.K, true);
                    if (vt6Var.b && !vt6Var.d()) {
                        StringBuilder m = gp9.m(i2, "vthumb://", ":");
                        m.append(vt6Var.I);
                        imageView.p(m.toString(), null, jwb.R4);
                        return;
                    }
                    StringBuilder m2 = gp9.m(i2, "thumb://", ":");
                    m2.append(vt6Var.I);
                    imageView.p(m2.toString(), null, jwb.R4);
                    return;
                } else {
                    imageView.setImageDrawable(jwb.R4);
                    return;
                }
            }
            e0.f((zt6) vg8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        vg8 vg8Var = this.a;
        int childCount = vg8Var.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = vg8Var.L.getChildAt(i2);
            if (childAt.getTag() != null) {
                of8 of8Var = (of8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                lt6 lt6Var = vg8Var.K;
                if (lt6Var == null ? !(intValue < 0 || intValue >= vg8Var.f.size()) : !(intValue < 0 || intValue >= lt6Var.e.size())) {
                    if (intValue == i) {
                        of8Var.h(true);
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
    public final ys5 k(int i) {
        of8 e0 = this.a.e0(i);
        if (e0 != null) {
            return e0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean t() {
        vg8 vg8Var = this.a;
        vg8Var.t0.q(0, true, true);
        vg8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        vg8 vg8Var = this.a;
        ArrayList arrayList = vg8Var.f;
        HashMap hashMap = vg8Var.b;
        lt6 lt6Var = vg8Var.K;
        if (lt6Var != null) {
            if (i >= 0 && i < lt6Var.e.size() && hashMap.containsKey(Integer.valueOf(((vt6) lt6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((zt6) arrayList.get(i)).B)) {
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
