package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g62 extends ei8 {
    public ArrayList a = new ArrayList();
    public final j62 b;

    public g62(j62 j62Var) {
        this.b = j62Var;
    }

    @Override
    public final void C() {
        j62 j62Var = this.b;
        j62Var.c();
        j62Var.i(j62Var.T.h0, false);
    }

    @Override
    public final int D(int i, bmf bmfVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((ds6) this.a.get(i)).C);
            j62 j62Var = this.b;
            int indexOf = j62Var.h.indexOf(valueOf);
            ArrayList arrayList = j62Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    j62Var.h.remove(indexOf);
                    j62Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            j62Var.c();
            return j62Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ds6 ds6Var;
        ArrayList arrayList;
        j62 j62Var = this.b;
        k62 k62Var = j62Var.T;
        ArrayList arrayList2 = j62Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (ds6Var = (ds6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            i62 i62Var = null;
            h62 h62Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                i62Var = (i62) arrayList2.get(i2);
                if (i62Var != null && (arrayList = i62Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        h62 h62Var2 = (h62) arrayList.get(i3);
                        if (h62Var2 != null && h62Var2.b == ds6Var && h62Var2.k > 0.5d) {
                            h62Var = (h62) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (h62Var != null) {
                        break;
                    }
                }
            }
            if (i62Var != null && h62Var != null) {
                li8 li8Var = new li8();
                int[] iArr = new int[2];
                j62Var.getLocationInWindow(iArr);
                li8Var.b = iArr[0];
                li8Var.c = iArr[1] + ((int) i62Var.a);
                li8Var.k = 1.0f;
                li8Var.d = j62Var;
                ImageReceiver imageReceiver = h62Var.c;
                li8Var.a = imageReceiver;
                li8Var.e = imageReceiver.o();
                li8Var.h = r4;
                RectF rectF = h62Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                li8Var.j = (int) (-j62Var.getY());
                li8Var.i = j62Var.getHeight() - ((int) (((-j62Var.getY()) + k62Var.N.getHeight()) - k62Var.d.h0()));
                return li8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((ds6) obj).C);
        j62 j62Var = this.b;
        if (j62Var.h.size() > 1 && (indexOf = j62Var.h.indexOf(valueOf)) >= 0) {
            j62Var.h.remove(indexOf);
            j62Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        ds6 ds6Var;
        if (i >= 0 && i < this.a.size() && (ds6Var = (ds6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(ds6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        ds6 ds6Var;
        ArrayList arrayList;
        boolean z;
        j62 j62Var = this.b;
        ArrayList arrayList2 = j62Var.b;
        if (i >= 0 && i < this.a.size() && (ds6Var = (ds6) this.a.get(i)) != null) {
            int i2 = ds6Var.C;
            j62Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                i62 i62Var = (i62) arrayList2.get(i3);
                if (i62Var != null && (arrayList = i62Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        h62 h62Var = (h62) arrayList.get(i4);
                        if (h62Var != null && h62Var.b.C == i2) {
                            h62Var.f(ds6Var);
                        }
                    }
                    e62 e62Var = i62Var.k;
                    if (e62Var != null && ((ArrayList) e62Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) i62Var.k.f).size(); i5++) {
                            if (((ds6) ((ArrayList) i62Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) i62Var.k.f).set(i5, ds6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        i62Var.b(i62Var.k, true);
                    }
                }
            }
            j62Var.g();
            j62Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((ds6) this.a.get(i)).C));
        }
        return false;
    }
}
