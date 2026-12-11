package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r72 extends nk8 {
    public ArrayList a = new ArrayList();
    public final u72 b;

    public r72(u72 u72Var) {
        this.b = u72Var;
    }

    @Override
    public final void C() {
        u72 u72Var = this.b;
        u72Var.c();
        u72Var.i(u72Var.Q.e0, false);
    }

    @Override
    public final int D(int i, wmc wmcVar) {
        if (i >= 0 && i < this.a.size()) {
            Integer valueOf = Integer.valueOf(((vt6) this.a.get(i)).C);
            u72 u72Var = this.b;
            int indexOf = u72Var.h.indexOf(valueOf);
            ArrayList arrayList = u72Var.h;
            if (indexOf >= 0) {
                if (arrayList.size() > 1) {
                    u72Var.h.remove(indexOf);
                    u72Var.c();
                    return indexOf;
                }
                return -1;
            }
            arrayList.add(valueOf);
            u72Var.c();
            return u72Var.h.size() - 1;
        }
        return -1;
    }

    @Override
    public final int G() {
        return this.b.h.size();
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vt6 vt6Var;
        ArrayList arrayList;
        u72 u72Var = this.b;
        v72 v72Var = u72Var.Q;
        ArrayList arrayList2 = u72Var.b;
        if (i >= 0 && i < this.a.size() && w(i) && (vt6Var = (vt6) this.a.get(i)) != null) {
            int size = arrayList2.size();
            t72 t72Var = null;
            s72 s72Var = null;
            for (int i2 = 0; i2 < size; i2++) {
                t72Var = (t72) arrayList2.get(i2);
                if (t72Var != null && (arrayList = t72Var.h) != null) {
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        s72 s72Var2 = (s72) arrayList.get(i3);
                        if (s72Var2 != null && s72Var2.b == vt6Var && s72Var2.k > 0.5d) {
                            s72Var = (s72) arrayList.get(i3);
                            break;
                        }
                        i3++;
                    }
                    if (s72Var != null) {
                        break;
                    }
                }
            }
            if (t72Var != null && s72Var != null) {
                vk8 vk8Var = new vk8();
                int[] iArr = new int[2];
                u72Var.getLocationInWindow(iArr);
                vk8Var.b = iArr[0];
                vk8Var.c = iArr[1] + ((int) t72Var.a);
                vk8Var.k = 1.0f;
                vk8Var.d = u72Var;
                ImageReceiver imageReceiver = s72Var.c;
                vk8Var.a = imageReceiver;
                vk8Var.e = imageReceiver.p();
                vk8Var.h = r4;
                RectF rectF = s72Var.q;
                int[] iArr2 = {(int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom};
                vk8Var.j = (int) (-u72Var.getY());
                vk8Var.i = u72Var.getHeight() - ((int) (((-u72Var.getY()) + v72Var.K.getHeight()) - v72Var.d.i0()));
                return vk8Var;
            }
        }
        return null;
    }

    @Override
    public final int R(Object obj) {
        int indexOf;
        Integer valueOf = Integer.valueOf(((vt6) obj).C);
        u72 u72Var = this.b;
        if (u72Var.h.size() > 1 && (indexOf = u72Var.h.indexOf(valueOf)) >= 0) {
            u72Var.h.remove(indexOf);
            u72Var.c();
            return indexOf;
        }
        return -1;
    }

    @Override
    public final int S(int i) {
        vt6 vt6Var;
        if (i >= 0 && i < this.a.size() && (vt6Var = (vt6) this.a.get(i)) != null) {
            return this.b.h.indexOf(Integer.valueOf(vt6Var.C));
        }
        return -1;
    }

    @Override
    public final void X(int i) {
        vt6 vt6Var;
        ArrayList arrayList;
        boolean z;
        u72 u72Var = this.b;
        ArrayList arrayList2 = u72Var.b;
        if (i >= 0 && i < this.a.size() && (vt6Var = (vt6) this.a.get(i)) != null) {
            int i2 = vt6Var.C;
            u72Var.invalidate();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                t72 t72Var = (t72) arrayList2.get(i3);
                if (t72Var != null && (arrayList = t72Var.h) != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        s72 s72Var = (s72) arrayList.get(i4);
                        if (s72Var != null && s72Var.b.C == i2) {
                            s72Var.f(vt6Var);
                        }
                    }
                    p72 p72Var = t72Var.k;
                    if (p72Var != null && ((ArrayList) p72Var.f) != null) {
                        z = false;
                        for (int i5 = 0; i5 < ((ArrayList) t72Var.k.f).size(); i5++) {
                            if (((vt6) ((ArrayList) t72Var.k.f).get(i5)).C == i2) {
                                ((ArrayList) t72Var.k.f).set(i5, vt6Var);
                                z = true;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        t72Var.b(t72Var.k, true);
                    }
                }
            }
            u72Var.g();
            u72Var.invalidate();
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
            return this.b.h.contains(Integer.valueOf(((vt6) this.a.get(i)).C));
        }
        return false;
    }
}
