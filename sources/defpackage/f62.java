package defpackage;

import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class f62 extends gg8 {
    public ArrayList a = new ArrayList();
    public final i62 b;

    public f62(i62 i62Var) {
        this.b = i62Var;
    }

    @Override
    public final void C() {
        i62 i62Var = this.b;
        i62Var.c();
        i62Var.i(i62Var.Q.Q, false);
    }

    @Override
    public final int D(int i, nic nicVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((uq6) this.a.get(i)).C);
            i62 i62Var = this.b;
            int indexOf = i62Var.h.indexOf(valueOf);
            ArrayList arrayList = i62Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    i62Var.h.remove(indexOf);
                    i62Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            i62Var.c();
            return i62Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uq6 uq6Var;
        ArrayList arrayList;
        i62 i62Var = this.b;
        ArrayList arrayList2 = i62Var.b;
        j62 j62Var = i62Var.Q;
        if (i >= 0 && i < this.a.size() && w(i) && (uq6Var = (uq6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            h62 h62Var = null;
            g62 g62Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                h62Var = (h62) arrayList2.get(i2);
                if (h62Var != null && (arrayList = h62Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        g62 g62Var2 = (g62) arrayList.get(i3);
                        if (g62Var2 != null && g62Var2.b == uq6Var && g62Var2.k > 0.5d) {
                            g62Var = (g62) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (g62Var != null) {
                        break;
                    }
                }
            }
            if (h62Var != null && g62Var != null) {
                ng8 ng8Var = new ng8();
                int[] iArr = new int[2];
                i62Var.getLocationInWindow(iArr);
                if (Build.VERSION.SDK_INT < 26) {
                    iArr[0] = iArr[0] - j62Var.b.Q();
                }
                ng8Var.b = iArr[0];
                ng8Var.c = iArr[1] + ((int) h62Var.a);
                ng8Var.k = 1.0f;
                ng8Var.d = i62Var;
                ImageReceiver imageReceiver = g62Var.c;
                ng8Var.a = imageReceiver;
                ng8Var.e = imageReceiver.p();
                ng8Var.h = r3;
                RectF rectF = g62Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                ng8Var.j = (int) (-i62Var.getY());
                ng8Var.i = i62Var.getHeight() - ((int) (((-i62Var.getY()) + j62Var.r.getHeight()) - j62Var.b.U0()));
                return ng8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((uq6) obj).C);
        i62 i62Var = this.b;
        if (i62Var.h.size() > 1 && (indexOf = i62Var.h.indexOf(valueOf)) >= 0) {
            i62Var.h.remove(indexOf);
            i62Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        uq6 uq6Var;
        if (i >= 0 && i < this.a.size() && (uq6Var = (uq6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(uq6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        uq6 uq6Var;
        ArrayList arrayList;
        boolean z;
        i62 i62Var = this.b;
        ArrayList arrayList2 = i62Var.b;
        if (i >= 0 && i < this.a.size() && (uq6Var = (uq6) this.a.get(i)) != null) {
            int i2 = uq6Var.C;
            i62Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                h62 h62Var = (h62) arrayList2.get(i3);
                if (h62Var != null && (arrayList = h62Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        g62 g62Var = (g62) arrayList.get(i4);
                        if (g62Var != null && g62Var.b.C == i2) {
                            g62Var.f(uq6Var);
                        }
                    }
                    d62 d62Var = h62Var.k;
                    if (d62Var != null && ((ArrayList) d62Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) h62Var.k.f).size(); i5++) {
                            if (((uq6) ((ArrayList) h62Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) h62Var.k.f).set(i5, uq6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        h62Var.b(h62Var.k, true);
                    }
                }
            }
            i62Var.g();
            i62Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((uq6) this.a.get(i)).C));
        }
        return false;
    }
}
