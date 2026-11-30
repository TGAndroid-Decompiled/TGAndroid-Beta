package defpackage;

import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e62 extends ye8 {
    public ArrayList a = new ArrayList();
    public final h62 b;

    public e62(h62 h62Var) {
        this.b = h62Var;
    }

    @Override
    public final void C() {
        h62 h62Var = this.b;
        h62Var.c();
        h62Var.i(h62Var.Q.Q, false);
    }

    @Override
    public final int D(int i, fhc fhcVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((rp6) this.a.get(i)).C);
            h62 h62Var = this.b;
            int indexOf = h62Var.h.indexOf(valueOf);
            ArrayList arrayList = h62Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    h62Var.h.remove(indexOf);
                    h62Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            h62Var.c();
            return h62Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rp6 rp6Var;
        ArrayList arrayList;
        h62 h62Var = this.b;
        ArrayList arrayList2 = h62Var.b;
        i62 i62Var = h62Var.Q;
        if (i >= 0 && i < this.a.size() && w(i) && (rp6Var = (rp6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            g62 g62Var = null;
            f62 f62Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                g62Var = (g62) arrayList2.get(i2);
                if (g62Var != null && (arrayList = g62Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        f62 f62Var2 = (f62) arrayList.get(i3);
                        if (f62Var2 != null && f62Var2.b == rp6Var && f62Var2.k > 0.5d) {
                            f62Var = (f62) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (f62Var != null) {
                        break;
                    }
                }
            }
            if (g62Var != null && f62Var != null) {
                ff8 ff8Var = new ff8();
                int[] iArr = new int[2];
                h62Var.getLocationInWindow(iArr);
                if (Build.VERSION.SDK_INT < 26) {
                    iArr[0] = iArr[0] - i62Var.b.Q();
                }
                ff8Var.b = iArr[0];
                ff8Var.c = iArr[1] + ((int) g62Var.a);
                ff8Var.k = 1.0f;
                ff8Var.d = h62Var;
                ImageReceiver imageReceiver = f62Var.c;
                ff8Var.a = imageReceiver;
                ff8Var.e = imageReceiver.p();
                ff8Var.h = r3;
                RectF rectF = f62Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                ff8Var.j = (int) (-h62Var.getY());
                ff8Var.i = h62Var.getHeight() - ((int) (((-h62Var.getY()) + i62Var.r.getHeight()) - i62Var.b.U0()));
                return ff8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((rp6) obj).C);
        h62 h62Var = this.b;
        if (h62Var.h.size() > 1 && (indexOf = h62Var.h.indexOf(valueOf)) >= 0) {
            h62Var.h.remove(indexOf);
            h62Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        rp6 rp6Var;
        if (i >= 0 && i < this.a.size() && (rp6Var = (rp6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(rp6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        rp6 rp6Var;
        ArrayList arrayList;
        boolean z;
        h62 h62Var = this.b;
        ArrayList arrayList2 = h62Var.b;
        if (i >= 0 && i < this.a.size() && (rp6Var = (rp6) this.a.get(i)) != null) {
            int i2 = rp6Var.C;
            h62Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                g62 g62Var = (g62) arrayList2.get(i3);
                if (g62Var != null && (arrayList = g62Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        f62 f62Var = (f62) arrayList.get(i4);
                        if (f62Var != null && f62Var.b.C == i2) {
                            f62Var.f(rp6Var);
                        }
                    }
                    c62 c62Var = g62Var.k;
                    if (c62Var != null && ((ArrayList) c62Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) g62Var.k.f).size(); i5++) {
                            if (((rp6) ((ArrayList) g62Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) g62Var.k.f).set(i5, rp6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        g62Var.b(g62Var.k, true);
                    }
                }
            }
            h62Var.g();
            h62Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((rp6) this.a.get(i)).C));
        }
        return false;
    }
}
