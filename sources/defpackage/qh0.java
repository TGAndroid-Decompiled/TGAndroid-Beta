package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class qh0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final xp c = new xp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final pt3 d = new pt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public nzb f;
    public vm8 g;
    public kc3 h;

    public abstract boolean a(nx6 nx6Var);

    public final xp b(d47 d47Var) {
        return new xp((CopyOnWriteArrayList) this.c.d, 0, d47Var, (byte) 9);
    }

    public abstract gy6 c(d47 d47Var, z17 z17Var, long j);

    public final void d(e47 e47Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(e47Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(e47 e47Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(e47Var);
        if (isEmpty) {
            g();
        }
    }

    public nzb h() {
        return null;
    }

    public abstract nx6 i();

    public boolean j() {
        return true;
    }

    public final void l(e47 e47Var, vm8 vm8Var, kc3 kc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        q4f.f(z);
        this.g = vm8Var;
        this.h = kc3Var;
        nzb nzbVar = this.f;
        this.a.add(e47Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(e47Var);
            kc3Var.getClass();
            m(kc3Var);
        } else if (nzbVar != null) {
            f(e47Var);
            e47Var.a(this, nzbVar);
        }
    }

    public abstract void m(hac hacVar);

    public final void n(nzb nzbVar) {
        this.f = nzbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((e47) obj).a(this, nzbVar);
        }
    }

    public void o(gy6 gy6Var) {
        yl5[] yl5VarArr;
        xl5[] xl5VarArr;
        zk5 zk5Var = (zk5) gy6Var;
        zk5Var.b.e.remove(zk5Var);
        for (yl5 yl5Var : zk5Var.K) {
            if (yl5Var.U) {
                for (xl5 xl5Var : yl5Var.M) {
                    xl5Var.l();
                    mt3 mt3Var = xl5Var.h;
                    if (mt3Var != null) {
                        mt3Var.c(xl5Var.e);
                        xl5Var.h = null;
                        xl5Var.g = null;
                    }
                }
            }
            wk5 wk5Var = yl5Var.d;
            int m = wk5Var.s.m();
            ld3 ld3Var = wk5Var.g;
            Uri b = wk5Var.e[m].b();
            kd3 kd3Var = (kd3) ld3Var.d.get(b);
            if (kd3Var != null) {
                HashMap hashMap = kd3Var.b;
                q4f.p(hashMap.containsKey(b));
                jd3 jd3Var = (jd3) hashMap.get(b);
                jd3Var.getClass();
                jd3Var.x = false;
            }
            wk5Var.o = null;
            yl5Var.s.h0(yl5Var);
            yl5Var.I.removeCallbacksAndMessages(null);
            yl5Var.Y = true;
            yl5Var.J.clear();
        }
        zk5Var.H = null;
    }

    public final void p(e47 e47Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(e47Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(e47Var);
    }

    public abstract void q();

    public final void r(qt3 qt3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ot3 ot3Var = (ot3) it.next();
            if (ot3Var.b == qt3Var) {
                copyOnWriteArrayList.remove(ot3Var);
            }
        }
    }

    public final void s(h47 h47Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            g47 g47Var = (g47) it.next();
            if (g47Var.b == h47Var) {
                copyOnWriteArrayList.remove(g47Var);
            }
        }
    }

    public abstract void t(nx6 nx6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
