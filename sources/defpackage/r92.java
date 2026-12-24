package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r92 extends wt8 {
    public ArrayList a = new ArrayList();
    public final u92 b;

    public r92(u92 u92Var) {
        this.b = u92Var;
    }

    @Override
    public final void C() {
        u92 u92Var = this.b;
        u92Var.c();
        u92Var.i(u92Var.T.h0, false);
    }

    @Override
    public final int D(int i, n0d n0dVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((a27) this.a.get(i)).C);
            u92 u92Var = this.b;
            int indexOf = u92Var.h.indexOf(valueOf);
            ArrayList arrayList = u92Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    u92Var.h.remove(indexOf);
                    u92Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            u92Var.c();
            return u92Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        a27 a27Var;
        ArrayList arrayList;
        u92 u92Var = this.b;
        v92 v92Var = u92Var.T;
        ArrayList arrayList2 = u92Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (a27Var = (a27) this.a.get(i)) != null) {
            int size = arrayList2.size();
            t92 t92Var = null;
            s92 s92Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                t92Var = (t92) arrayList2.get(i2);
                if (t92Var != null && (arrayList = t92Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        s92 s92Var2 = (s92) arrayList.get(i3);
                        if (s92Var2 != null && s92Var2.b == a27Var && s92Var2.k > 0.5d) {
                            s92Var = (s92) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (s92Var != null) {
                        break;
                    }
                }
            }
            if (t92Var != null && s92Var != null) {
                du8 du8Var = new du8();
                int[] iArr = new int[2];
                u92Var.getLocationInWindow(iArr);
                du8Var.b = iArr[0];
                du8Var.c = iArr[1] + ((int) t92Var.a);
                du8Var.k = 1.0f;
                du8Var.d = u92Var;
                ImageReceiver imageReceiver = s92Var.c;
                du8Var.a = imageReceiver;
                du8Var.e = imageReceiver.o();
                du8Var.h = r4;
                RectF rectF = s92Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                du8Var.j = (int) (-u92Var.getY());
                du8Var.i = u92Var.getHeight() - ((int) (((-u92Var.getY()) + v92Var.N.getHeight()) - v92Var.d.h0()));
                return du8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((a27) obj).C);
        u92 u92Var = this.b;
        if (u92Var.h.size() > 1 && (indexOf = u92Var.h.indexOf(valueOf)) >= 0) {
            u92Var.h.remove(indexOf);
            u92Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        a27 a27Var;
        if (i >= 0 && i < this.a.size() && (a27Var = (a27) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(a27Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        a27 a27Var;
        ArrayList arrayList;
        boolean z;
        u92 u92Var = this.b;
        ArrayList arrayList2 = u92Var.b;
        if (i >= 0 && i < this.a.size() && (a27Var = (a27) this.a.get(i)) != null) {
            int i2 = a27Var.C;
            u92Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                t92 t92Var = (t92) arrayList2.get(i3);
                if (t92Var != null && (arrayList = t92Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        s92 s92Var = (s92) arrayList.get(i4);
                        if (s92Var != null && s92Var.b.C == i2) {
                            s92Var.f(a27Var);
                        }
                    }
                    p92 p92Var = t92Var.k;
                    if (p92Var != null && ((ArrayList) p92Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) t92Var.k.f).size(); i5++) {
                            if (((a27) ((ArrayList) t92Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) t92Var.k.f).set(i5, a27Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        t92Var.b(t92Var.k, true);
                    }
                }
            }
            u92Var.g();
            u92Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((a27) this.a.get(i)).C));
        }
        return false;
    }
}
