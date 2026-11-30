package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class rg0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kp c = new kp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final zr3 d = new zr3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public xvb f;
    public sj8 g;
    public xa3 h;

    public abstract boolean a(lv6 lv6Var);

    public final kp b(a27 a27Var) {
        return new kp((CopyOnWriteArrayList) this.c.d, 0, a27Var, (byte) 9);
    }

    public abstract ew6 c(a27 a27Var, wz6 wz6Var, long j);

    public final void d(b27 b27Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(b27Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(b27 b27Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(b27Var);
        if (isEmpty) {
            g();
        }
    }

    public xvb h() {
        return null;
    }

    public abstract lv6 i();

    public boolean j() {
        return true;
    }

    public final void l(b27 b27Var, sj8 sj8Var, xa3 xa3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        u0f.f(z);
        this.g = sj8Var;
        this.h = xa3Var;
        xvb xvbVar = this.f;
        this.a.add(b27Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(b27Var);
            xa3Var.getClass();
            m(xa3Var);
        } else if (xvbVar != null) {
            f(b27Var);
            b27Var.a(this, xvbVar);
        }
    }

    public abstract void m(t6c t6cVar);

    public final void n(xvb xvbVar) {
        this.f = xvbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((b27) obj).a(this, xvbVar);
        }
    }

    public void o(ew6 ew6Var) {
        yj5[] yj5VarArr;
        xj5[] xj5VarArr;
        zi5 zi5Var = (zi5) ew6Var;
        zi5Var.b.e.remove(zi5Var);
        for (yj5 yj5Var : zi5Var.K) {
            if (yj5Var.U) {
                for (xj5 xj5Var : yj5Var.M) {
                    xj5Var.l();
                    wr3 wr3Var = xj5Var.h;
                    if (wr3Var != null) {
                        wr3Var.c(xj5Var.e);
                        xj5Var.h = null;
                        xj5Var.g = null;
                    }
                }
            }
            wi5 wi5Var = yj5Var.d;
            int m = wi5Var.s.m();
            yb3 yb3Var = wi5Var.g;
            Uri b = wi5Var.e[m].b();
            xb3 xb3Var = (xb3) yb3Var.d.get(b);
            if (xb3Var != null) {
                HashMap hashMap = xb3Var.b;
                u0f.p(hashMap.containsKey(b));
                wb3 wb3Var = (wb3) hashMap.get(b);
                wb3Var.getClass();
                wb3Var.x = false;
            }
            wi5Var.o = null;
            yj5Var.s.c0(yj5Var);
            yj5Var.I.removeCallbacksAndMessages(null);
            yj5Var.Y = true;
            yj5Var.J.clear();
        }
        zi5Var.H = null;
    }

    public final void p(b27 b27Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(b27Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(b27Var);
    }

    public abstract void q();

    public final void r(as3 as3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            if (yr3Var.b == as3Var) {
                copyOnWriteArrayList.remove(yr3Var);
            }
        }
    }

    public final void s(e27 e27Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            d27 d27Var = (d27) it.next();
            if (d27Var.b == e27Var) {
                copyOnWriteArrayList.remove(d27Var);
            }
        }
    }

    public abstract void t(lv6 lv6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
