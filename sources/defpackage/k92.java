package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k92 extends st8 {
    public ArrayList a = new ArrayList();
    public final n92 b;

    public k92(n92 n92Var) {
        this.b = n92Var;
    }

    @Override
    public final void C() {
        n92 n92Var = this.b;
        n92Var.c();
        n92Var.i(n92Var.T.h0, false);
    }

    @Override
    public final int D(int i, sje sjeVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((t17) this.a.get(i)).C);
            n92 n92Var = this.b;
            int indexOf = n92Var.h.indexOf(valueOf);
            ArrayList arrayList = n92Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    n92Var.h.remove(indexOf);
                    n92Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            n92Var.c();
            return n92Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        t17 t17Var;
        ArrayList arrayList;
        n92 n92Var = this.b;
        o92 o92Var = n92Var.T;
        ArrayList arrayList2 = n92Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (t17Var = (t17) this.a.get(i)) != null) {
            int size = arrayList2.size();
            m92 m92Var = null;
            l92 l92Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                m92Var = (m92) arrayList2.get(i2);
                if (m92Var != null && (arrayList = m92Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        l92 l92Var2 = (l92) arrayList.get(i3);
                        if (l92Var2 != null && l92Var2.b == t17Var && l92Var2.k > 0.5d) {
                            l92Var = (l92) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (l92Var != null) {
                        break;
                    }
                }
            }
            if (m92Var != null && l92Var != null) {
                zt8 zt8Var = new zt8();
                int[] iArr = new int[2];
                n92Var.getLocationInWindow(iArr);
                zt8Var.b = iArr[0];
                zt8Var.c = iArr[1] + ((int) m92Var.a);
                zt8Var.k = 1.0f;
                zt8Var.d = n92Var;
                ImageReceiver imageReceiver = l92Var.c;
                zt8Var.a = imageReceiver;
                zt8Var.e = imageReceiver.o();
                zt8Var.h = r4;
                RectF rectF = l92Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                zt8Var.j = (int) (-n92Var.getY());
                zt8Var.i = n92Var.getHeight() - ((int) (((-n92Var.getY()) + o92Var.N.getHeight()) - o92Var.d.i0()));
                return zt8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((t17) obj).C);
        n92 n92Var = this.b;
        if (n92Var.h.size() > 1 && (indexOf = n92Var.h.indexOf(valueOf)) >= 0) {
            n92Var.h.remove(indexOf);
            n92Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        t17 t17Var;
        if (i >= 0 && i < this.a.size() && (t17Var = (t17) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(t17Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        t17 t17Var;
        ArrayList arrayList;
        boolean z;
        n92 n92Var = this.b;
        ArrayList arrayList2 = n92Var.b;
        if (i >= 0 && i < this.a.size() && (t17Var = (t17) this.a.get(i)) != null) {
            int i2 = t17Var.C;
            n92Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                m92 m92Var = (m92) arrayList2.get(i3);
                if (m92Var != null && (arrayList = m92Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        l92 l92Var = (l92) arrayList.get(i4);
                        if (l92Var != null && l92Var.b.C == i2) {
                            l92Var.f(t17Var);
                        }
                    }
                    i92 i92Var = m92Var.k;
                    if (i92Var != null && ((ArrayList) i92Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) m92Var.k.f).size(); i5++) {
                            if (((t17) ((ArrayList) m92Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) m92Var.k.f).set(i5, t17Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        m92Var.b(m92Var.k, true);
                    }
                }
            }
            n92Var.g();
            n92Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((t17) this.a.get(i)).C));
        }
        return false;
    }
}
