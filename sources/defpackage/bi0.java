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
    public l2c f;
    public fp8 g;
    public gd3 h;

    public abstract boolean a(nz6 nz6Var);

    public final kq b(c67 c67Var) {
        return new kq((CopyOnWriteArrayList) this.c.d, 0, c67Var, (byte) 9);
    }

    public abstract f07 c(c67 c67Var, y37 y37Var, long j);

    public final void d(d67 d67Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(d67Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(d67 d67Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(d67Var);
        if (isEmpty) {
            g();
        }
    }

    public l2c h() {
        return null;
    }

    public abstract nz6 i();

    public boolean j() {
        return true;
    }

    public final void l(d67 d67Var, fp8 fp8Var, gd3 gd3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        o7f.f(z);
        this.g = fp8Var;
        this.h = gd3Var;
        l2c l2cVar = this.f;
        this.a.add(d67Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(d67Var);
            gd3Var.getClass();
            m(gd3Var);
        } else if (l2cVar != null) {
            f(d67Var);
            d67Var.a(this, l2cVar);
        }
    }

    public abstract void m(fdc fdcVar);

    public final void n(l2c l2cVar) {
        this.f = l2cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d67) obj).a(this, l2cVar);
        }
    }

    public void o(f07 f07Var) {
        ho5[] ho5VarArr;
        go5[] go5VarArr;
        in5 in5Var = (in5) f07Var;
        in5Var.b.e.remove(in5Var);
        for (ho5 ho5Var : in5Var.K) {
            if (ho5Var.U) {
                for (go5 go5Var : ho5Var.M) {
                    go5Var.l();
                    ju3 ju3Var = go5Var.h;
                    if (ju3Var != null) {
                        ju3Var.c(go5Var.e);
                        go5Var.h = null;
                        go5Var.g = null;
                    }
                }
            }
            fn5 fn5Var = ho5Var.d;
            int m = fn5Var.s.m();
            ie3 ie3Var = fn5Var.g;
            Uri b = fn5Var.e[m].b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            if (he3Var != null) {
                HashMap hashMap = he3Var.b;
                o7f.p(hashMap.containsKey(b));
                ge3 ge3Var = (ge3) hashMap.get(b);
                ge3Var.getClass();
                ge3Var.x = false;
            }
            fn5Var.o = null;
            ho5Var.s.d0(ho5Var);
            ho5Var.I.removeCallbacksAndMessages(null);
            ho5Var.Y = true;
            ho5Var.J.clear();
        }
        in5Var.H = null;
    }

    public final void p(d67 d67Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(d67Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(d67Var);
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

    public final void s(g67 g67Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            f67 f67Var = (f67) it.next();
            if (f67Var.b == g67Var) {
                copyOnWriteArrayList.remove(f67Var);
            }
        }
    }

    public abstract void t(nz6 nz6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
