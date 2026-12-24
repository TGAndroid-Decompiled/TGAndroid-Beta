package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class nj0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final lr c = new lr(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final iy3 d = new iy3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public wcc f;
    public jx8 g;
    public yf3 h;

    public abstract boolean a(s67 s67Var);

    public final lr b(fd7 fd7Var) {
        return new lr((CopyOnWriteArrayList) this.c.d, 0, fd7Var, (byte) 10);
    }

    public abstract j77 c(fd7 fd7Var, b73 b73Var, long j);

    public final void d(gd7 gd7Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(gd7Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(gd7 gd7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(gd7Var);
        if (isEmpty) {
            g();
        }
    }

    public wcc h() {
        return null;
    }

    public abstract s67 i();

    public boolean j() {
        return true;
    }

    public final void l(gd7 gd7Var, jx8 jx8Var, yf3 yf3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        this.g = jx8Var;
        this.h = yf3Var;
        wcc wccVar = this.f;
        this.a.add(gd7Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(gd7Var);
            yf3Var.getClass();
            m(yf3Var);
        } else if (wccVar != null) {
            f(gd7Var);
            gd7Var.a(this, wccVar);
        }
    }

    public abstract void m(snc sncVar);

    public final void n(wcc wccVar) {
        this.f = wccVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gd7) obj).a(this, wccVar);
        }
    }

    public void o(j77 j77Var) {
        gu5[] gu5VarArr;
        fu5[] fu5VarArr;
        ht5 ht5Var = (ht5) j77Var;
        ht5Var.b.e.remove(ht5Var);
        for (gu5 gu5Var : ht5Var.N) {
            if (gu5Var.X) {
                for (fu5 fu5Var : gu5Var.P) {
                    fu5Var.l();
                    fy3 fy3Var = fu5Var.h;
                    if (fy3Var != null) {
                        fy3Var.c(fu5Var.e);
                        fu5Var.h = null;
                        fu5Var.g = null;
                    }
                }
            }
            et5 et5Var = gu5Var.d;
            int m = et5Var.s.m();
            hh3 hh3Var = et5Var.g;
            Uri b = et5Var.e[m].b();
            gh3 gh3Var = (gh3) hh3Var.d.get(b);
            if (gh3Var != null) {
                HashMap hashMap = gh3Var.b;
                alf.q(hashMap.containsKey(b));
                fh3 fh3Var = (fh3) hashMap.get(b);
                fh3Var.getClass();
                fh3Var.x = false;
            }
            et5Var.o = null;
            gu5Var.s.l0(gu5Var);
            gu5Var.L.removeCallbacksAndMessages(null);
            gu5Var.b0 = true;
            gu5Var.M.clear();
        }
        ht5Var.K = null;
    }

    public final void p(gd7 gd7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(gd7Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(gd7Var);
    }

    public abstract void q();

    public final void r(jy3 jy3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            if (hy3Var.b == jy3Var) {
                copyOnWriteArrayList.remove(hy3Var);
            }
        }
    }

    public final void s(jd7 jd7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            id7 id7Var = (id7) it.next();
            if (id7Var.b == jd7Var) {
                copyOnWriteArrayList.remove(id7Var);
            }
        }
    }

    public abstract void t(s67 s67Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
