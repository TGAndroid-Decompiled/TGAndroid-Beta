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
    public final lu3 d = new lu3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public h2c f;
    public cp8 g;
    public gd3 h;

    public abstract boolean a(kz6 kz6Var);

    public final kq b(z57 z57Var) {
        return new kq((CopyOnWriteArrayList) this.c.d, 0, z57Var, (byte) 9);
    }

    public abstract c07 c(z57 z57Var, v37 v37Var, long j);

    public final void d(a67 a67Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(a67Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(a67 a67Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(a67Var);
        if (isEmpty) {
            g();
        }
    }

    public h2c h() {
        return null;
    }

    public abstract kz6 i();

    public boolean j() {
        return true;
    }

    public final void l(a67 a67Var, cp8 cp8Var, gd3 gd3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        k7f.f(z);
        this.g = cp8Var;
        this.h = gd3Var;
        h2c h2cVar = this.f;
        this.a.add(a67Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(a67Var);
            gd3Var.getClass();
            m(gd3Var);
        } else if (h2cVar != null) {
            f(a67Var);
            a67Var.a(this, h2cVar);
        }
    }

    public abstract void m(bdc bdcVar);

    public final void n(h2c h2cVar) {
        this.f = h2cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a67) obj).a(this, h2cVar);
        }
    }

    public void o(c07 c07Var) {
        eo5[] eo5VarArr;
        do5[] do5VarArr;
        fn5 fn5Var = (fn5) c07Var;
        fn5Var.b.e.remove(fn5Var);
        for (eo5 eo5Var : fn5Var.K) {
            if (eo5Var.U) {
                for (do5 do5Var : eo5Var.M) {
                    do5Var.l();
                    iu3 iu3Var = do5Var.h;
                    if (iu3Var != null) {
                        iu3Var.c(do5Var.e);
                        do5Var.h = null;
                        do5Var.g = null;
                    }
                }
            }
            cn5 cn5Var = eo5Var.d;
            int m = cn5Var.s.m();
            ie3 ie3Var = cn5Var.g;
            Uri b = cn5Var.e[m].b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            if (he3Var != null) {
                HashMap hashMap = he3Var.b;
                k7f.p(hashMap.containsKey(b));
                ge3 ge3Var = (ge3) hashMap.get(b);
                ge3Var.getClass();
                ge3Var.x = false;
            }
            cn5Var.o = null;
            eo5Var.s.d0(eo5Var);
            eo5Var.I.removeCallbacksAndMessages(null);
            eo5Var.Y = true;
            eo5Var.J.clear();
        }
        fn5Var.H = null;
    }

    public final void p(a67 a67Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(a67Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(a67Var);
    }

    public abstract void q();

    public final void r(mu3 mu3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            if (ku3Var.b == mu3Var) {
                copyOnWriteArrayList.remove(ku3Var);
            }
        }
    }

    public final void s(d67 d67Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            c67 c67Var = (c67) it.next();
            if (c67Var.b == d67Var) {
                copyOnWriteArrayList.remove(c67Var);
            }
        }
    }

    public abstract void t(kz6 kz6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
