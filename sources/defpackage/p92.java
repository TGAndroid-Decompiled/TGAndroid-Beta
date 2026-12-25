package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class p92 extends ws8 {
    public ArrayList a = new ArrayList();
    public final s92 b;

    public p92(s92 s92Var) {
        this.b = s92Var;
    }

    @Override
    public final void C() {
        s92 s92Var = this.b;
        s92Var.c();
        s92Var.i(s92Var.T.h0, false);
    }

    @Override
    public final int D(int i, bzc bzcVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((l17) this.a.get(i)).C);
            s92 s92Var = this.b;
            int indexOf = s92Var.h.indexOf(valueOf);
            ArrayList arrayList = s92Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    s92Var.h.remove(indexOf);
                    s92Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            s92Var.c();
            return s92Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        l17 l17Var;
        ArrayList arrayList;
        s92 s92Var = this.b;
        t92 t92Var = s92Var.T;
        ArrayList arrayList2 = s92Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (l17Var = (l17) this.a.get(i)) != null) {
            int size = arrayList2.size();
            r92 r92Var = null;
            q92 q92Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                r92Var = (r92) arrayList2.get(i2);
                if (r92Var != null && (arrayList = r92Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        q92 q92Var2 = (q92) arrayList.get(i3);
                        if (q92Var2 != null && q92Var2.b == l17Var && q92Var2.k > 0.5d) {
                            q92Var = (q92) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (q92Var != null) {
                        break;
                    }
                }
            }
            if (r92Var != null && q92Var != null) {
                dt8 dt8Var = new dt8();
                int[] iArr = new int[2];
                s92Var.getLocationInWindow(iArr);
                dt8Var.b = iArr[0];
                dt8Var.c = iArr[1] + ((int) r92Var.a);
                dt8Var.k = 1.0f;
                dt8Var.d = s92Var;
                ImageReceiver imageReceiver = q92Var.c;
                dt8Var.a = imageReceiver;
                dt8Var.e = imageReceiver.o();
                dt8Var.h = r4;
                RectF rectF = q92Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                dt8Var.j = (int) (-s92Var.getY());
                dt8Var.i = s92Var.getHeight() - ((int) (((-s92Var.getY()) + t92Var.N.getHeight()) - t92Var.d.h0()));
                return dt8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((l17) obj).C);
        s92 s92Var = this.b;
        if (s92Var.h.size() > 1 && (indexOf = s92Var.h.indexOf(valueOf)) >= 0) {
            s92Var.h.remove(indexOf);
            s92Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        l17 l17Var;
        if (i >= 0 && i < this.a.size() && (l17Var = (l17) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(l17Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        l17 l17Var;
        ArrayList arrayList;
        boolean z;
        s92 s92Var = this.b;
        ArrayList arrayList2 = s92Var.b;
        if (i >= 0 && i < this.a.size() && (l17Var = (l17) this.a.get(i)) != null) {
            int i2 = l17Var.C;
            s92Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                r92 r92Var = (r92) arrayList2.get(i3);
                if (r92Var != null && (arrayList = r92Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        q92 q92Var = (q92) arrayList.get(i4);
                        if (q92Var != null && q92Var.b.C == i2) {
                            q92Var.f(l17Var);
                        }
                    }
                    n92 n92Var = r92Var.k;
                    if (n92Var != null && ((ArrayList) n92Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) r92Var.k.f).size(); i5++) {
                            if (((l17) ((ArrayList) r92Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) r92Var.k.f).set(i5, l17Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        r92Var.b(r92Var.k, true);
                    }
                }
            }
            s92Var.g();
            s92Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((l17) this.a.get(i)).C));
        }
        return false;
    }
}
