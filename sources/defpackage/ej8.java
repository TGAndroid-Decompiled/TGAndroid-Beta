package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ej8 extends zm8 {
    public final kj8 a;

    public ej8(kj8 kj8Var) {
        this.a = kj8Var;
    }

    @Override
    public final int D(int i, ydf ydfVar) {
        int j0;
        boolean z;
        kj8 kj8Var = this.a;
        ArrayList arrayList = kj8Var.f;
        ArrayList arrayList2 = kj8Var.c;
        rv6 rv6Var = kj8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (rv6Var != null) {
            if (i >= 0 && i < rv6Var.e.size()) {
                bw6 bw6Var = (bw6) rv6Var.e.get(i);
                j0 = kj8Var.j0(-1, bw6Var);
                if (j0 == -1) {
                    bw6Var.s = ydfVar;
                    j0 = arrayList2.indexOf(Integer.valueOf(bw6Var.C));
                    z = true;
                } else {
                    bw6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            fw6 fw6Var = (fw6) arrayList.get(i);
            j0 = kj8Var.j0(-1, fw6Var);
            if (j0 == -1) {
                fw6Var.s = ydfVar;
                j0 = arrayList2.indexOf(fw6Var.B);
                z = true;
            } else {
                fw6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = kj8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = kj8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                ei8 ei8Var = (ei8) childAt;
                if (kj8Var.e) {
                    i2 = j0;
                }
                ei8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        kj8Var.v0(i3);
        kj8Var.w0.g();
        return j0;
    }

    @Override
    public final void F() {
        kj8 kj8Var = this.a;
        int childCount = kj8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kj8Var.O.getChildAt(i);
            if (childAt instanceof ei8) {
                ((ei8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        kj8 kj8Var = this.a;
        ArrayList arrayList = kj8Var.f;
        rv6 rv6Var = kj8Var.N;
        if (kj8Var.b.isEmpty()) {
            if (rv6Var != null) {
                if (i >= 0 && i < rv6Var.e.size()) {
                    bw6 bw6Var = (bw6) rv6Var.e.get(i);
                    bw6Var.s = ydfVar;
                    kj8Var.j0(-1, bw6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                fw6 fw6Var = (fw6) arrayList.get(i);
                fw6Var.s = ydfVar;
                kj8Var.j0(-1, fw6Var);
            } else {
                return;
            }
        }
        kj8Var.r0(i2, z);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        kj8 kj8Var = this.a;
        ei8 l0 = kj8Var.l0(i);
        if (l0 != null) {
            cg0 imageView = l0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            gn8 gn8Var = new gn8();
            gn8Var.b = iArr[0];
            gn8Var.c = iArr[1];
            gn8Var.d = kj8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            gn8Var.a = imageReceiver;
            gn8Var.e = imageReceiver.o();
            gn8Var.k = l0.getScale();
            l0.k(false);
            return gn8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        kj8 kj8Var = this.a;
        ArrayList arrayList = kj8Var.c;
        HashMap hashMap = kj8Var.b;
        if (obj instanceof bw6) {
            obj2 = Integer.valueOf(((bw6) obj).C);
        } else if (obj instanceof fw6) {
            obj2 = ((fw6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (kj8Var.e) {
                kj8Var.u0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        kj8 kj8Var = this.a;
        rv6 rv6Var = kj8Var.N;
        ei8 l0 = kj8Var.l0(i);
        if (l0 != null) {
            if (rv6Var != null) {
                cg0 imageView = l0.getImageView();
                imageView.r();
                bw6 bw6Var = (bw6) rv6Var.e.get(i);
                String str = bw6Var.c;
                int i2 = bw6Var.C;
                if (str != null) {
                    imageView.p(str, null, yle.L4);
                    return;
                } else if (bw6Var.I != null) {
                    imageView.s(bw6Var.J, bw6Var.K, true);
                    if (bw6Var.b && !bw6Var.d()) {
                        StringBuilder m = mob.m(i2, "vthumb://", ":");
                        m.append(bw6Var.I);
                        imageView.p(m.toString(), null, yle.L4);
                        return;
                    }
                    StringBuilder m2 = mob.m(i2, "thumb://", ":");
                    m2.append(bw6Var.I);
                    imageView.p(m2.toString(), null, yle.L4);
                    return;
                } else {
                    imageView.setImageDrawable(yle.L4);
                    return;
                }
            }
            l0.i((fw6) kj8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        kj8 kj8Var = this.a;
        int childCount = kj8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = kj8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                ei8 ei8Var = (ei8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                rv6 rv6Var = kj8Var.N;
                if (rv6Var == null ? !(intValue < 0 || intValue >= kj8Var.f.size()) : !(intValue < 0 || intValue >= rv6Var.e.size())) {
                    if (intValue == i) {
                        ei8Var.k(true);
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
    public final cu5 k(int i) {
        ei8 l0 = this.a.l0(i);
        if (l0 != null) {
            return l0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        kj8 kj8Var = this.a;
        kj8Var.w0.n(0, true, true);
        kj8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        kj8 kj8Var = this.a;
        ArrayList arrayList = kj8Var.f;
        HashMap hashMap = kj8Var.b;
        rv6 rv6Var = kj8Var.N;
        if (rv6Var != null) {
            if (i >= 0 && i < rv6Var.e.size() && hashMap.containsKey(Integer.valueOf(((bw6) rv6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((fw6) arrayList.get(i)).B)) {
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
