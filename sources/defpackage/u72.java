package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class u72 extends xk8 {
    public ArrayList a = new ArrayList();
    public final x72 b;

    public u72(x72 x72Var) {
        this.b = x72Var;
    }

    @Override
    public final void C() {
        x72 x72Var = this.b;
        x72Var.c();
        x72Var.i(x72Var.Q.e0, false);
    }

    @Override
    public final int D(int i, gnc gncVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((hu6) this.a.get(i)).C);
            x72 x72Var = this.b;
            int indexOf = x72Var.h.indexOf(valueOf);
            ArrayList arrayList = x72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    x72Var.h.remove(indexOf);
                    x72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            x72Var.c();
            return x72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hu6 hu6Var;
        ArrayList arrayList;
        x72 x72Var = this.b;
        y72 y72Var = x72Var.Q;
        ArrayList arrayList2 = x72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (hu6Var = (hu6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            w72 w72Var = null;
            v72 v72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                w72Var = (w72) arrayList2.get(i2);
                if (w72Var != null && (arrayList = w72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        v72 v72Var2 = (v72) arrayList.get(i3);
                        if (v72Var2 != null && v72Var2.b == hu6Var && v72Var2.k > 0.5d) {
                            v72Var = (v72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (v72Var != null) {
                        break;
                    }
                }
            }
            if (w72Var != null && v72Var != null) {
                el8 el8Var = new el8();
                int[] iArr = new int[2];
                x72Var.getLocationInWindow(iArr);
                el8Var.b = iArr[0];
                el8Var.c = iArr[1] + ((int) w72Var.a);
                el8Var.k = 1.0f;
                el8Var.d = x72Var;
                ImageReceiver imageReceiver = v72Var.c;
                el8Var.a = imageReceiver;
                el8Var.e = imageReceiver.p();
                el8Var.h = r4;
                RectF rectF = v72Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                el8Var.j = (int) (-x72Var.getY());
                el8Var.i = x72Var.getHeight() - ((int) (((-x72Var.getY()) + y72Var.K.getHeight()) - y72Var.d.i0()));
                return el8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((hu6) obj).C);
        x72 x72Var = this.b;
        if (x72Var.h.size() > 1 && (indexOf = x72Var.h.indexOf(valueOf)) >= 0) {
            x72Var.h.remove(indexOf);
            x72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        hu6 hu6Var;
        if (i >= 0 && i < this.a.size() && (hu6Var = (hu6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(hu6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        hu6 hu6Var;
        ArrayList arrayList;
        boolean z;
        x72 x72Var = this.b;
        ArrayList arrayList2 = x72Var.b;
        if (i >= 0 && i < this.a.size() && (hu6Var = (hu6) this.a.get(i)) != null) {
            int i2 = hu6Var.C;
            x72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                w72 w72Var = (w72) arrayList2.get(i3);
                if (w72Var != null && (arrayList = w72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        v72 v72Var = (v72) arrayList.get(i4);
                        if (v72Var != null && v72Var.b.C == i2) {
                            v72Var.f(hu6Var);
                        }
                    }
                    s72 s72Var = w72Var.k;
                    if (s72Var != null && ((ArrayList) s72Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) w72Var.k.f).size(); i5++) {
                            if (((hu6) ((ArrayList) w72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) w72Var.k.f).set(i5, hu6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        w72Var.b(w72Var.k, true);
                    }
                }
            }
            x72Var.g();
            x72Var.invalidate();
        }
    }

    @Override
    public final ArrayList d() {
        return this.b.h;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final HashMap u() {
        return this.b.d;
    }

    @Override
    public final boolean w(int i) {
        if (i >= 0 && i < this.a.size()) {
            return this.b.h.contains(Integer.valueOf(((hu6) this.a.get(i)).C));
        }
        return false;
    }
}
