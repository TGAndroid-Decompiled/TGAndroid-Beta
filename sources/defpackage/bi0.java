package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class bi0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kq c = new kq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final mu3 d = new mu3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public j2c f;
    public dp8 g;
    public gd3 h;

    public abstract boolean a(lz6 lz6Var);

    public final kq b(a67 a67Var) {
        return new kq((CopyOnWriteArrayList) this.c.d, 0, a67Var, (byte) 9);
    }

    public abstract d07 c(a67 a67Var, w37 w37Var, long j);

    public final void d(b67 b67Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(b67Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(b67 b67Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(b67Var);
        if (isEmpty) {
            g();
        }
    }

    public j2c h() {
        return null;
    }

    public abstract lz6 i();

    public boolean j() {
        return true;
    }

    public final void l(b67 b67Var, dp8 dp8Var, gd3 gd3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        m7f.f(z);
        this.g = dp8Var;
        this.h = gd3Var;
        j2c j2cVar = this.f;
        this.a.add(b67Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(b67Var);
            gd3Var.getClass();
            m(gd3Var);
        } else if (j2cVar != null) {
            f(b67Var);
            b67Var.a(this, j2cVar);
        }
    }

    public abstract void m(ddc ddcVar);

    public final void n(j2c j2cVar) {
        this.f = j2cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((b67) obj).a(this, j2cVar);
        }
    }

    public void o(d07 d07Var) {
        fo5[] fo5VarArr;
        eo5[] eo5VarArr;
        gn5 gn5Var = (gn5) d07Var;
        gn5Var.b.e.remove(gn5Var);
        for (fo5 fo5Var : gn5Var.K) {
            if (fo5Var.U) {
                for (eo5 eo5Var : fo5Var.M) {
                    eo5Var.l();
                    ju3 ju3Var = eo5Var.h;
                    if (ju3Var != null) {
                        ju3Var.c(eo5Var.e);
                        eo5Var.h = null;
                        eo5Var.g = null;
                    }
                }
            }
            dn5 dn5Var = fo5Var.d;
            int m = dn5Var.s.m();
            ie3 ie3Var = dn5Var.g;
            Uri b = dn5Var.e[m].b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            if (he3Var != null) {
                HashMap hashMap = he3Var.b;
                m7f.p(hashMap.containsKey(b));
                ge3 ge3Var = (ge3) hashMap.get(b);
                ge3Var.getClass();
                ge3Var.x = false;
            }
            dn5Var.o = null;
            fo5Var.s.d0(fo5Var);
            fo5Var.I.removeCallbacksAndMessages(null);
            fo5Var.Y = true;
            fo5Var.J.clear();
        }
        gn5Var.H = null;
    }

    public final void p(b67 b67Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(b67Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(b67Var);
    }

    public abstract void q();

    public final void r(nu3 nu3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            if (lu3Var.b == nu3Var) {
                copyOnWriteArrayList.remove(lu3Var);
            }
        }
    }

    public final void s(e67 e67Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            d67 d67Var = (d67) it.next();
            if (d67Var.b == e67Var) {
                copyOnWriteArrayList.remove(d67Var);
            }
        }
    }

    public abstract void t(lz6 lz6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
