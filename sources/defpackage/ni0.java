package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ni0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final lq c = new lq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final ax3 d = new ax3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public uac f;
    public wv8 g;
    public ve3 h;

    public abstract boolean a(g57 g57Var);

    public final lq b(sb7 sb7Var) {
        return new lq((CopyOnWriteArrayList) this.c.d, 0, sb7Var, (byte) 10);
    }

    public abstract x57 c(sb7 sb7Var, re3 re3Var, long j);

    public final void d(tb7 tb7Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(tb7Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(tb7 tb7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(tb7Var);
        if (isEmpty) {
            g();
        }
    }

    public uac h() {
        return null;
    }

    public abstract g57 i();

    public boolean j() {
        return true;
    }

    public final void l(tb7 tb7Var, wv8 wv8Var, ve3 ve3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        this.g = wv8Var;
        this.h = ve3Var;
        uac uacVar = this.f;
        this.a.add(tb7Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(tb7Var);
            ve3Var.getClass();
            m(ve3Var);
        } else if (uacVar != null) {
            f(tb7Var);
            tb7Var.a(this, uacVar);
        }
    }

    public abstract void m(olc olcVar);

    public final void n(uac uacVar) {
        this.f = uacVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tb7) obj).a(this, uacVar);
        }
    }

    public void o(x57 x57Var) {
        zs5[] zs5VarArr;
        ys5[] ys5VarArr;
        as5 as5Var = (as5) x57Var;
        as5Var.b.e.remove(as5Var);
        for (zs5 zs5Var : as5Var.N) {
            if (zs5Var.X) {
                for (ys5 ys5Var : zs5Var.P) {
                    ys5Var.l();
                    xw3 xw3Var = ys5Var.h;
                    if (xw3Var != null) {
                        xw3Var.c(ys5Var.e);
                        ys5Var.h = null;
                        ys5Var.g = null;
                    }
                }
            }
            xr5 xr5Var = zs5Var.d;
            int m = xr5Var.s.m();
            dg3 dg3Var = xr5Var.g;
            Uri b = xr5Var.e[m].b();
            cg3 cg3Var = (cg3) dg3Var.d.get(b);
            if (cg3Var != null) {
                HashMap hashMap = cg3Var.b;
                nif.q(hashMap.containsKey(b));
                bg3 bg3Var = (bg3) hashMap.get(b);
                bg3Var.getClass();
                bg3Var.x = false;
            }
            xr5Var.o = null;
            zs5Var.s.i0(zs5Var);
            zs5Var.L.removeCallbacksAndMessages(null);
            zs5Var.b0 = true;
            zs5Var.M.clear();
        }
        as5Var.K = null;
    }

    public final void p(tb7 tb7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(tb7Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(tb7Var);
    }

    public abstract void q();

    public final void r(bx3 bx3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            zw3 zw3Var = (zw3) it.next();
            if (zw3Var.b == bx3Var) {
                copyOnWriteArrayList.remove(zw3Var);
            }
        }
    }

    public final void s(wb7 wb7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            vb7 vb7Var = (vb7) it.next();
            if (vb7Var.b == wb7Var) {
                copyOnWriteArrayList.remove(vb7Var);
            }
        }
    }

    public abstract void t(g57 g57Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
