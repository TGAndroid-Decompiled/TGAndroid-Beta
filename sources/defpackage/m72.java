package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class m72 extends kn8 {
    public ArrayList a = new ArrayList();
    public final p72 b;

    public m72(p72 p72Var) {
        this.b = p72Var;
    }

    @Override
    public final void C() {
        p72 p72Var = this.b;
        p72Var.c();
        p72Var.i(p72Var.Q.e0, false);
    }

    @Override
    public final int D(int i, fsc fscVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((xv6) this.a.get(i)).C);
            p72 p72Var = this.b;
            int indexOf = p72Var.h.indexOf(valueOf);
            ArrayList arrayList = p72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    p72Var.h.remove(indexOf);
                    p72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            p72Var.c();
            return p72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xv6 xv6Var;
        ArrayList arrayList;
        p72 p72Var = this.b;
        q72 q72Var = p72Var.Q;
        ArrayList arrayList2 = p72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (xv6Var = (xv6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            o72 o72Var = null;
            n72 n72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                o72Var = (o72) arrayList2.get(i2);
                if (o72Var != null && (arrayList = o72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        n72 n72Var2 = (n72) arrayList.get(i3);
                        if (n72Var2 != null && n72Var2.b == xv6Var && n72Var2.k > 0.5d) {
                            n72Var = (n72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (n72Var != null) {
                        break;
                    }
                }
            }
            if (o72Var != null && n72Var != null) {
                rn8 rn8Var = new rn8();
                int[] iArr = new int[2];
                p72Var.getLocationInWindow(iArr);
                rn8Var.b = iArr[0];
                rn8Var.c = iArr[1] + ((int) o72Var.a);
                rn8Var.k = 1.0f;
                rn8Var.d = p72Var;
                ImageReceiver imageReceiver = n72Var.c;
                rn8Var.a = imageReceiver;
                rn8Var.e = imageReceiver.o();
                rn8Var.h = r4;
                RectF rectF = n72Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                rn8Var.j = (int) (-p72Var.getY());
                rn8Var.i = p72Var.getHeight() - ((int) (((-p72Var.getY()) + q72Var.K.getHeight()) - q72Var.d.h0()));
                return rn8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((xv6) obj).C);
        p72 p72Var = this.b;
        if (p72Var.h.size() > 1 && (indexOf = p72Var.h.indexOf(valueOf)) >= 0) {
            p72Var.h.remove(indexOf);
            p72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        xv6 xv6Var;
        if (i >= 0 && i < this.a.size() && (xv6Var = (xv6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(xv6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        xv6 xv6Var;
        ArrayList arrayList;
        boolean z;
        p72 p72Var = this.b;
        ArrayList arrayList2 = p72Var.b;
        if (i >= 0 && i < this.a.size() && (xv6Var = (xv6) this.a.get(i)) != null) {
            int i2 = xv6Var.C;
            p72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                o72 o72Var = (o72) arrayList2.get(i3);
                if (o72Var != null && (arrayList = o72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        n72 n72Var = (n72) arrayList.get(i4);
                        if (n72Var != null && n72Var.b.C == i2) {
                            n72Var.f(xv6Var);
                        }
                    }
                    k72 k72Var = o72Var.k;
                    if (k72Var != null && ((ArrayList) k72Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) o72Var.k.f).size(); i5++) {
                            if (((xv6) ((ArrayList) o72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) o72Var.k.f).set(i5, xv6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        o72Var.b(o72Var.k, true);
                    }
                }
            }
            p72Var.g();
            p72Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((xv6) this.a.get(i)).C));
        }
        return false;
    }
}
