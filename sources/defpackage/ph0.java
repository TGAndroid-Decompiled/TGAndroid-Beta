package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ph0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final wp c = new wp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final nt3 d = new nt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public xxb f;
    public ol8 g;
    public kc3 h;

    public abstract boolean a(cx6 cx6Var);

    public final wp b(s37 s37Var) {
        return new wp((CopyOnWriteArrayList) this.c.d, 0, s37Var, (byte) 9);
    }

    public abstract ux6 c(s37 s37Var, o17 o17Var, long j);

    public final void d(t37 t37Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(t37Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(t37 t37Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(t37Var);
        if (isEmpty) {
            g();
        }
    }

    public xxb h() {
        return null;
    }

    public abstract cx6 i();

    public boolean j() {
        return true;
    }

    public final void l(t37 t37Var, ol8 ol8Var, kc3 kc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        w2f.f(z);
        this.g = ol8Var;
        this.h = kc3Var;
        xxb xxbVar = this.f;
        this.a.add(t37Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(t37Var);
            kc3Var.getClass();
            m(kc3Var);
        } else if (xxbVar != null) {
            f(t37Var);
            t37Var.a(this, xxbVar);
        }
    }

    public abstract void m(t8c t8cVar);

    public final void n(xxb xxbVar) {
        this.f = xxbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t37) obj).a(this, xxbVar);
        }
    }

    public void o(ux6 ux6Var) {
        ql5[] ql5VarArr;
        pl5[] pl5VarArr;
        rk5 rk5Var = (rk5) ux6Var;
        rk5Var.b.e.remove(rk5Var);
        for (ql5 ql5Var : rk5Var.K) {
            if (ql5Var.U) {
                for (pl5 pl5Var : ql5Var.M) {
                    pl5Var.l();
                    kt3 kt3Var = pl5Var.h;
                    if (kt3Var != null) {
                        kt3Var.c(pl5Var.e);
                        pl5Var.h = null;
                        pl5Var.g = null;
                    }
                }
            }
            nk5 nk5Var = ql5Var.d;
            int m = nk5Var.s.m();
            ld3 ld3Var = nk5Var.g;
            Uri b = nk5Var.e[m].b();
            kd3 kd3Var = (kd3) ld3Var.d.get(b);
            if (kd3Var != null) {
                HashMap hashMap = kd3Var.b;
                w2f.p(hashMap.containsKey(b));
                jd3 jd3Var = (jd3) hashMap.get(b);
                jd3Var.getClass();
                jd3Var.x = false;
            }
            nk5Var.o = null;
            ql5Var.s.h0(ql5Var);
            ql5Var.I.removeCallbacksAndMessages(null);
            ql5Var.Y = true;
            ql5Var.J.clear();
        }
        rk5Var.H = null;
    }

    public final void p(t37 t37Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(t37Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(t37Var);
    }

    public abstract void q();

    public final void r(ot3 ot3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            if (mt3Var.b == ot3Var) {
                copyOnWriteArrayList.remove(mt3Var);
            }
        }
    }

    public final void s(w37 w37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            v37 v37Var = (v37) it.next();
            if (v37Var.b == w37Var) {
                copyOnWriteArrayList.remove(v37Var);
            }
        }
    }

    public abstract void t(cx6 cx6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
