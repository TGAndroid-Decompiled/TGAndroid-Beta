package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ie8 extends ei8 {
    public final pe8 a;

    public ie8(pe8 pe8Var) {
        this.a = pe8Var;
    }

    @Override
    public final int D(int i, bmf bmfVar) {
        int i0;
        boolean z;
        pe8 pe8Var = this.a;
        ArrayList arrayList = pe8Var.f;
        ArrayList arrayList2 = pe8Var.c;
        ur6 ur6Var = pe8Var.N;
        int i2 = -1;
        int i3 = 1;
        if (ur6Var != null) {
            if (i >= 0 && i < ur6Var.e.size()) {
                ds6 ds6Var = (ds6) ur6Var.e.get(i);
                i0 = pe8Var.i0(-1, ds6Var);
                if (i0 == -1) {
                    ds6Var.s = bmfVar;
                    i0 = arrayList2.indexOf(Integer.valueOf(ds6Var.C));
                    z = true;
                } else {
                    ds6Var.s = null;
                    z = false;
                }
            }
            return -1;
        }
        if (i >= 0 && i < arrayList.size()) {
            hs6 hs6Var = (hs6) arrayList.get(i);
            i0 = pe8Var.i0(-1, hs6Var);
            if (i0 == -1) {
                hs6Var.s = bmfVar;
                i0 = arrayList2.indexOf(hs6Var.B);
                z = true;
            } else {
                hs6Var.s = null;
                z = false;
            }
        }
        return -1;
        int childCount = pe8Var.O.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = pe8Var.O.getChildAt(i4);
            if (((Integer) childAt.getTag()).intValue() == i) {
                id8 id8Var = (id8) childAt;
                if (pe8Var.e) {
                    i2 = i0;
                }
                id8Var.e(i2, z, false);
            } else {
                i4++;
            }
        }
        if (!z) {
            i3 = 2;
        }
        pe8Var.u0(i3);
        pe8Var.w0.w();
        return i0;
    }

    @Override
    public final void F() {
        pe8 pe8Var = this.a;
        int childCount = pe8Var.O.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pe8Var.O.getChildAt(i);
            if (childAt instanceof id8) {
                ((id8) childAt).k(true);
            }
        }
    }

    @Override
    public final int G() {
        return this.a.b.size();
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        pe8 pe8Var = this.a;
        ArrayList arrayList = pe8Var.f;
        ur6 ur6Var = pe8Var.N;
        if (pe8Var.b.isEmpty()) {
            if (ur6Var != null) {
                if (i >= 0 && i < ur6Var.e.size()) {
                    ds6 ds6Var = (ds6) ur6Var.e.get(i);
                    ds6Var.s = bmfVar;
                    pe8Var.i0(-1, ds6Var);
                } else {
                    return;
                }
            } else if (i >= 0 && i < arrayList.size()) {
                hs6 hs6Var = (hs6) arrayList.get(i);
                hs6Var.s = bmfVar;
                pe8Var.i0(-1, hs6Var);
            } else {
                return;
            }
        }
        pe8Var.q0(i2, z);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pe8 pe8Var = this.a;
        id8 k0 = pe8Var.k0(i);
        if (k0 != null) {
            wf0 imageView = k0.getImageView();
            int[] iArr = new int[2];
            imageView.getLocationInWindow(iArr);
            li8 li8Var = new li8();
            li8Var.b = iArr[0];
            li8Var.c = iArr[1];
            li8Var.d = pe8Var.O;
            ImageReceiver imageReceiver = imageView.getImageReceiver();
            li8Var.a = imageReceiver;
            li8Var.e = imageReceiver.o();
            li8Var.k = k0.getScale();
            k0.k(false);
            return li8Var;
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        Object obj2;
        pe8 pe8Var = this.a;
        ArrayList arrayList = pe8Var.c;
        HashMap hashMap = pe8Var.b;
        if (obj instanceof ds6) {
            obj2 = Integer.valueOf(((ds6) obj).C);
        } else if (obj instanceof hs6) {
            obj2 = ((hs6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 != null && hashMap.containsKey(obj2)) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (pe8Var.e) {
                pe8Var.t0();
            }
            return indexOf;
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        pe8 pe8Var = this.a;
        ur6 ur6Var = pe8Var.N;
        id8 k0 = pe8Var.k0(i);
        if (k0 != null) {
            if (ur6Var != null) {
                wf0 imageView = k0.getImageView();
                imageView.r();
                ds6 ds6Var = (ds6) ur6Var.e.get(i);
                String str = ds6Var.c;
                int i2 = ds6Var.C;
                if (str != null) {
                    imageView.p(str, null, ave.L4);
                    return;
                } else if (ds6Var.I != null) {
                    imageView.s(ds6Var.J, ds6Var.K, true);
                    if (ds6Var.b && !ds6Var.d()) {
                        StringBuilder n = loa.n(i2, "vthumb://", ":");
                        n.append(ds6Var.I);
                        imageView.p(n.toString(), null, ave.L4);
                        return;
                    }
                    StringBuilder n2 = loa.n(i2, "thumb://", ":");
                    n2.append(ds6Var.I);
                    imageView.p(n2.toString(), null, ave.L4);
                    return;
                } else {
                    imageView.setImageDrawable(ave.L4);
                    return;
                }
            }
            k0.i((hs6) pe8Var.f.get(i));
        }
    }

    @Override
    public final void b0(int i) {
        pe8 pe8Var = this.a;
        int childCount = pe8Var.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = pe8Var.O.getChildAt(i2);
            if (childAt.getTag() != null) {
                id8 id8Var = (id8) childAt;
                int intValue = ((Integer) childAt.getTag()).intValue();
                ur6 ur6Var = pe8Var.N;
                if (ur6Var == null ? !(intValue < 0 || intValue >= pe8Var.f.size()) : !(intValue < 0 || intValue >= ur6Var.e.size())) {
                    if (intValue == i) {
                        id8Var.k(true);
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
    public final vq5 k(int i) {
        id8 k0 = this.a.k0(i);
        if (k0 != null) {
            return k0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override
    public final boolean t() {
        pe8 pe8Var = this.a;
        pe8Var.w0.d0(0, true, true);
        pe8Var.finishFragment();
        return true;
    }

    @Override
    public final HashMap u() {
        return this.a.b;
    }

    @Override
    public final boolean w(int i) {
        pe8 pe8Var = this.a;
        ArrayList arrayList = pe8Var.f;
        HashMap hashMap = pe8Var.b;
        ur6 ur6Var = pe8Var.N;
        if (ur6Var != null) {
            if (i >= 0 && i < ur6Var.e.size() && hashMap.containsKey(Integer.valueOf(((ds6) ur6Var.e.get(i)).C))) {
                return true;
            }
            return false;
        } else if (i >= 0 && i < arrayList.size() && hashMap.containsKey(((hs6) arrayList.get(i)).B)) {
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
