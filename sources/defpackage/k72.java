package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k72 extends hl8 {
    public ArrayList a = new ArrayList();
    public final n72 b;

    public k72(n72 n72Var) {
        this.b = n72Var;
    }

    @Override
    public final void C() {
        n72 n72Var = this.b;
        n72Var.c();
        n72Var.i(n72Var.T.h0, false);
    }

    @Override
    public final int D(int i, daf dafVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((uu6) this.a.get(i)).C);
            n72 n72Var = this.b;
            int indexOf = n72Var.h.indexOf(valueOf);
            ArrayList arrayList = n72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    n72Var.h.remove(indexOf);
                    n72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            n72Var.c();
            return n72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uu6 uu6Var;
        ArrayList arrayList;
        n72 n72Var = this.b;
        o72 o72Var = n72Var.T;
        ArrayList arrayList2 = n72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (uu6Var = (uu6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            m72 m72Var = null;
            l72 l72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                m72Var = (m72) arrayList2.get(i2);
                if (m72Var != null && (arrayList = m72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        l72 l72Var2 = (l72) arrayList.get(i3);
                        if (l72Var2 != null && l72Var2.b == uu6Var && l72Var2.k > 0.5d) {
                            l72Var = (l72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (l72Var != null) {
                        break;
                    }
                }
            }
            if (m72Var != null && l72Var != null) {
                ol8 ol8Var = new ol8();
                int[] iArr = new int[2];
                n72Var.getLocationInWindow(iArr);
                ol8Var.b = iArr[0];
                ol8Var.c = iArr[1] + ((int) m72Var.a);
                ol8Var.k = 1.0f;
                ol8Var.d = n72Var;
                ImageReceiver imageReceiver = l72Var.c;
                ol8Var.a = imageReceiver;
                ol8Var.e = imageReceiver.o();
                ol8Var.h = r4;
                RectF rectF = l72Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                ol8Var.j = (int) (-n72Var.getY());
                ol8Var.i = n72Var.getHeight() - ((int) (((-n72Var.getY()) + o72Var.N.getHeight()) - o72Var.d.i0()));
                return ol8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((uu6) obj).C);
        n72 n72Var = this.b;
        if (n72Var.h.size() > 1 && (indexOf = n72Var.h.indexOf(valueOf)) >= 0) {
            n72Var.h.remove(indexOf);
            n72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        uu6 uu6Var;
        if (i >= 0 && i < this.a.size() && (uu6Var = (uu6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(uu6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        uu6 uu6Var;
        ArrayList arrayList;
        boolean z;
        n72 n72Var = this.b;
        ArrayList arrayList2 = n72Var.b;
        if (i >= 0 && i < this.a.size() && (uu6Var = (uu6) this.a.get(i)) != null) {
            int i2 = uu6Var.C;
            n72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                m72 m72Var = (m72) arrayList2.get(i3);
                if (m72Var != null && (arrayList = m72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        l72 l72Var = (l72) arrayList.get(i4);
                        if (l72Var != null && l72Var.b.C == i2) {
                            l72Var.f(uu6Var);
                        }
                    }
                    i72 i72Var = m72Var.k;
                    if (i72Var != null && ((ArrayList) i72Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) m72Var.k.f).size(); i5++) {
                            if (((uu6) ((ArrayList) m72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) m72Var.k.f).set(i5, uu6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        m72Var.b(m72Var.k, true);
                    }
                }
            }
            n72Var.g();
            n72Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((uu6) this.a.get(i)).C));
        }
        return false;
    }
}
