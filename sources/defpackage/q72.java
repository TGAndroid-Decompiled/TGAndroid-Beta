package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q72 extends qj8 {
    public ArrayList a = new ArrayList();
    public final t72 b;

    public q72(t72 t72Var) {
        this.b = t72Var;
    }

    @Override
    public final void C() {
        t72 t72Var = this.b;
        t72Var.c();
        t72Var.i(t72Var.Q.e0, false);
    }

    @Override
    public final int D(int i, lmc lmcVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((ct6) this.a.get(i)).C);
            t72 t72Var = this.b;
            int indexOf = t72Var.h.indexOf(valueOf);
            ArrayList arrayList = t72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    t72Var.h.remove(indexOf);
                    t72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            t72Var.c();
            return t72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ct6 ct6Var;
        ArrayList arrayList;
        t72 t72Var = this.b;
        u72 u72Var = t72Var.Q;
        ArrayList arrayList2 = t72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (ct6Var = (ct6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            s72 s72Var = null;
            r72 r72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                s72Var = (s72) arrayList2.get(i2);
                if (s72Var != null && (arrayList = s72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        r72 r72Var2 = (r72) arrayList.get(i3);
                        if (r72Var2 != null && r72Var2.b == ct6Var && r72Var2.k > 0.5d) {
                            r72Var = (r72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (r72Var != null) {
                        break;
                    }
                }
            }
            if (s72Var != null && r72Var != null) {
                xj8 xj8Var = new xj8();
                int[] iArr = new int[2];
                t72Var.getLocationInWindow(iArr);
                xj8Var.b = iArr[0];
                xj8Var.c = iArr[1] + ((int) s72Var.a);
                xj8Var.k = 1.0f;
                xj8Var.d = t72Var;
                ImageReceiver imageReceiver = r72Var.c;
                xj8Var.a = imageReceiver;
                xj8Var.e = imageReceiver.p();
                xj8Var.h = r4;
                RectF rectF = r72Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                xj8Var.j = (int) (-t72Var.getY());
                xj8Var.i = t72Var.getHeight() - ((int) (((-t72Var.getY()) + u72Var.K.getHeight()) - u72Var.d.i0()));
                return xj8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((ct6) obj).C);
        t72 t72Var = this.b;
        if (t72Var.h.size() > 1 && (indexOf = t72Var.h.indexOf(valueOf)) >= 0) {
            t72Var.h.remove(indexOf);
            t72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        ct6 ct6Var;
        if (i >= 0 && i < this.a.size() && (ct6Var = (ct6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(ct6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ct6 ct6Var;
        ArrayList arrayList;
        boolean z;
        t72 t72Var = this.b;
        ArrayList arrayList2 = t72Var.b;
        if (i >= 0 && i < this.a.size() && (ct6Var = (ct6) this.a.get(i)) != null) {
            int i2 = ct6Var.C;
            t72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                s72 s72Var = (s72) arrayList2.get(i3);
                if (s72Var != null && (arrayList = s72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        r72 r72Var = (r72) arrayList.get(i4);
                        if (r72Var != null && r72Var.b.C == i2) {
                            r72Var.f(ct6Var);
                        }
                    }
                    o72 o72Var = s72Var.k;
                    if (o72Var != null && ((ArrayList) o72Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) s72Var.k.f).size(); i5++) {
                            if (((ct6) ((ArrayList) s72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) s72Var.k.f).set(i5, ct6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        s72Var.b(s72Var.k, true);
                    }
                }
            }
            t72Var.g();
            t72Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((ct6) this.a.get(i)).C));
        }
        return false;
    }
}
