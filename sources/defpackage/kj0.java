package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class kj0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jr c = new jr(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final cy3 d = new cy3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public awd f;
    public ex8 g;
    public qf3 h;

    public abstract boolean a(l67 l67Var);

    public final jr b(xc7 xc7Var) {
        return new jr((CopyOnWriteArrayList) this.c.d, 0, xc7Var, (byte) 10);
    }

    public abstract c77 c(xc7 xc7Var, t63 t63Var, long j);

    public final void d(yc7 yc7Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(yc7Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(yc7 yc7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(yc7Var);
        if (isEmpty) {
            g();
        }
    }

    public awd h() {
        return null;
    }

    public abstract l67 i();

    public boolean j() {
        return true;
    }

    public final void l(yc7 yc7Var, ex8 ex8Var, qf3 qf3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        this.g = ex8Var;
        this.h = qf3Var;
        awd awdVar = this.f;
        this.a.add(yc7Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(yc7Var);
            qf3Var.getClass();
            m(qf3Var);
        } else if (awdVar != null) {
            f(yc7Var);
            yc7Var.a(this, awdVar);
        }
    }

    public abstract void m(w6e w6eVar);

    public final void n(awd awdVar) {
        this.f = awdVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yc7) obj).a(this, awdVar);
        }
    }

    public void o(c77 c77Var) {
        xt5[] xt5VarArr;
        wt5[] wt5VarArr;
        ys5 ys5Var = (ys5) c77Var;
        ys5Var.b.e.remove(ys5Var);
        for (xt5 xt5Var : ys5Var.N) {
            if (xt5Var.X) {
                for (wt5 wt5Var : xt5Var.P) {
                    wt5Var.l();
                    zx3 zx3Var = wt5Var.h;
                    if (zx3Var != null) {
                        zx3Var.c(wt5Var.e);
                        wt5Var.h = null;
                        wt5Var.g = null;
                    }
                }
            }
            vs5 vs5Var = xt5Var.d;
            int m = vs5Var.s.m();
            zg3 zg3Var = vs5Var.g;
            Uri b = vs5Var.e[m].b();
            yg3 yg3Var = (yg3) zg3Var.d.get(b);
            if (yg3Var != null) {
                HashMap hashMap = yg3Var.b;
                i4h.q(hashMap.containsKey(b));
                xg3 xg3Var = (xg3) hashMap.get(b);
                xg3Var.getClass();
                xg3Var.x = false;
            }
            vs5Var.o = null;
            xt5Var.s.i0(xt5Var);
            xt5Var.L.removeCallbacksAndMessages(null);
            xt5Var.b0 = true;
            xt5Var.M.clear();
        }
        ys5Var.K = null;
    }

    public final void p(yc7 yc7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(yc7Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(yc7Var);
    }

    public abstract void q();

    public final void r(dy3 dy3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            if (by3Var.b == dy3Var) {
                copyOnWriteArrayList.remove(by3Var);
            }
        }
    }

    public final void s(bd7 bd7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ad7 ad7Var = (ad7) it.next();
            if (ad7Var.b == bd7Var) {
                copyOnWriteArrayList.remove(ad7Var);
            }
        }
    }

    public abstract void t(l67 l67Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
