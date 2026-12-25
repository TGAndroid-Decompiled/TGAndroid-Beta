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
    public final gy3 d = new gy3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public lbc f;
    public jw8 g;
    public wf3 h;

    public abstract boolean a(d67 d67Var);

    public final lr b(qc7 qc7Var) {
        return new lr((CopyOnWriteArrayList) this.c.d, 0, qc7Var, (byte) 10);
    }

    public abstract u67 c(qc7 qc7Var, z63 z63Var, long j);

    public final void d(rc7 rc7Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(rc7Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(rc7 rc7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(rc7Var);
        if (isEmpty) {
            g();
        }
    }

    public lbc h() {
        return null;
    }

    public abstract d67 i();

    public boolean j() {
        return true;
    }

    public final void l(rc7 rc7Var, jw8 jw8Var, wf3 wf3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        this.g = jw8Var;
        this.h = wf3Var;
        lbc lbcVar = this.f;
        this.a.add(rc7Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(rc7Var);
            wf3Var.getClass();
            m(wf3Var);
        } else if (lbcVar != null) {
            f(rc7Var);
            rc7Var.a(this, lbcVar);
        }
    }

    public abstract void m(kmc kmcVar);

    public final void n(lbc lbcVar) {
        this.f = lbcVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rc7) obj).a(this, lbcVar);
        }
    }

    public void o(u67 u67Var) {
        cu5[] cu5VarArr;
        bu5[] bu5VarArr;
        dt5 dt5Var = (dt5) u67Var;
        dt5Var.b.e.remove(dt5Var);
        for (cu5 cu5Var : dt5Var.N) {
            if (cu5Var.X) {
                for (bu5 bu5Var : cu5Var.P) {
                    bu5Var.l();
                    dy3 dy3Var = bu5Var.h;
                    if (dy3Var != null) {
                        dy3Var.c(bu5Var.e);
                        bu5Var.h = null;
                        bu5Var.g = null;
                    }
                }
            }
            at5 at5Var = cu5Var.d;
            int m = at5Var.s.m();
            fh3 fh3Var = at5Var.g;
            Uri b = at5Var.e[m].b();
            eh3 eh3Var = (eh3) fh3Var.d.get(b);
            if (eh3Var != null) {
                HashMap hashMap = eh3Var.b;
                tjf.q(hashMap.containsKey(b));
                dh3 dh3Var = (dh3) hashMap.get(b);
                dh3Var.getClass();
                dh3Var.x = false;
            }
            at5Var.o = null;
            cu5Var.s.l0(cu5Var);
            cu5Var.L.removeCallbacksAndMessages(null);
            cu5Var.b0 = true;
            cu5Var.M.clear();
        }
        dt5Var.K = null;
    }

    public final void p(rc7 rc7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(rc7Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(rc7Var);
    }

    public abstract void q();

    public final void r(hy3 hy3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            if (fy3Var.b == hy3Var) {
                copyOnWriteArrayList.remove(fy3Var);
            }
        }
    }

    public final void s(uc7 uc7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            tc7 tc7Var = (tc7) it.next();
            if (tc7Var.b == uc7Var) {
                copyOnWriteArrayList.remove(tc7Var);
            }
        }
    }

    public abstract void t(d67 d67Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
