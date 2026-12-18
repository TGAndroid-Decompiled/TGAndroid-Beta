package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class u82 extends js8 {
    public ArrayList a = new ArrayList();
    public final x82 b;

    public u82(x82 x82Var) {
        this.b = x82Var;
    }

    @Override
    public final void C() {
        x82 x82Var = this.b;
        x82Var.c();
        x82Var.i(x82Var.T.h0, false);
    }

    @Override
    public final int D(int i, byc bycVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((p07) this.a.get(i)).C);
            x82 x82Var = this.b;
            int indexOf = x82Var.h.indexOf(valueOf);
            ArrayList arrayList = x82Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    x82Var.h.remove(indexOf);
                    x82Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            x82Var.c();
            return x82Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        p07 p07Var;
        ArrayList arrayList;
        x82 x82Var = this.b;
        y82 y82Var = x82Var.T;
        ArrayList arrayList2 = x82Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (p07Var = (p07) this.a.get(i)) != null) {
            int size = arrayList2.size();
            w82 w82Var = null;
            v82 v82Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                w82Var = (w82) arrayList2.get(i2);
                if (w82Var != null && (arrayList = w82Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        v82 v82Var2 = (v82) arrayList.get(i3);
                        if (v82Var2 != null && v82Var2.b == p07Var && v82Var2.k > 0.5d) {
                            v82Var = (v82) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (v82Var != null) {
                        break;
                    }
                }
            }
            if (w82Var != null && v82Var != null) {
                qs8 qs8Var = new qs8();
                int[] iArr = new int[2];
                x82Var.getLocationInWindow(iArr);
                qs8Var.b = iArr[0];
                qs8Var.c = iArr[1] + ((int) w82Var.a);
                qs8Var.k = 1.0f;
                qs8Var.d = x82Var;
                ImageReceiver imageReceiver = v82Var.c;
                qs8Var.a = imageReceiver;
                qs8Var.e = imageReceiver.o();
                qs8Var.h = r4;
                RectF rectF = v82Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                qs8Var.j = (int) (-x82Var.getY());
                qs8Var.i = x82Var.getHeight() - ((int) (((-x82Var.getY()) + y82Var.N.getHeight()) - y82Var.d.h0()));
                return qs8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((p07) obj).C);
        x82 x82Var = this.b;
        if (x82Var.h.size() > 1 && (indexOf = x82Var.h.indexOf(valueOf)) >= 0) {
            x82Var.h.remove(indexOf);
            x82Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        p07 p07Var;
        if (i >= 0 && i < this.a.size() && (p07Var = (p07) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(p07Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        p07 p07Var;
        ArrayList arrayList;
        boolean z;
        x82 x82Var = this.b;
        ArrayList arrayList2 = x82Var.b;
        if (i >= 0 && i < this.a.size() && (p07Var = (p07) this.a.get(i)) != null) {
            int i2 = p07Var.C;
            x82Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                w82 w82Var = (w82) arrayList2.get(i3);
                if (w82Var != null && (arrayList = w82Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        v82 v82Var = (v82) arrayList.get(i4);
                        if (v82Var != null && v82Var.b.C == i2) {
                            v82Var.f(p07Var);
                        }
                    }
                    s82 s82Var = w82Var.k;
                    if (s82Var != null && ((ArrayList) s82Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) w82Var.k.f).size(); i5++) {
                            if (((p07) ((ArrayList) w82Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) w82Var.k.f).set(i5, p07Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        w82Var.b(w82Var.k, true);
                    }
                }
            }
            x82Var.g();
            x82Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((p07) this.a.get(i)).C));
        }
        return false;
    }
}
