package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ch0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jp c = new jp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final us3 d = new us3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public cxb f;
    public wk8 g;
    public rb3 h;

    public abstract boolean a(jw6 jw6Var);

    public final jp b(z27 z27Var) {
        return new jp((CopyOnWriteArrayList) this.c.d, 0, z27Var, (byte) 9);
    }

    public abstract cx6 c(z27 z27Var, v07 v07Var, long j);

    public final void d(a37 a37Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(a37Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(a37 a37Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(a37Var);
        if (isEmpty) {
            g();
        }
    }

    public cxb h() {
        return null;
    }

    public abstract jw6 i();

    public boolean j() {
        return true;
    }

    public final void l(a37 a37Var, wk8 wk8Var, rb3 rb3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        x1f.f(z);
        this.g = wk8Var;
        this.h = rb3Var;
        cxb cxbVar = this.f;
        this.a.add(a37Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(a37Var);
            rb3Var.getClass();
            m(rb3Var);
        } else if (cxbVar != null) {
            f(a37Var);
            a37Var.a(this, cxbVar);
        }
    }

    public abstract void m(y7c y7cVar);

    public final void n(cxb cxbVar) {
        this.f = cxbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a37) obj).a(this, cxbVar);
        }
    }

    public void o(cx6 cx6Var) {
        wk5[] wk5VarArr;
        vk5[] vk5VarArr;
        xj5 xj5Var = (xj5) cx6Var;
        xj5Var.b.e.remove(xj5Var);
        for (wk5 wk5Var : xj5Var.K) {
            if (wk5Var.U) {
                for (vk5 vk5Var : wk5Var.M) {
                    vk5Var.l();
                    rs3 rs3Var = vk5Var.h;
                    if (rs3Var != null) {
                        rs3Var.c(vk5Var.e);
                        vk5Var.h = null;
                        vk5Var.g = null;
                    }
                }
            }
            tj5 tj5Var = wk5Var.d;
            int m = tj5Var.s.m();
            sc3 sc3Var = tj5Var.g;
            Uri b = tj5Var.e[m].b();
            rc3 rc3Var = (rc3) sc3Var.d.get(b);
            if (rc3Var != null) {
                HashMap hashMap = rc3Var.b;
                x1f.p(hashMap.containsKey(b));
                qc3 qc3Var = (qc3) hashMap.get(b);
                qc3Var.getClass();
                qc3Var.x = false;
            }
            tj5Var.o = null;
            wk5Var.s.g0(wk5Var);
            wk5Var.I.removeCallbacksAndMessages(null);
            wk5Var.Y = true;
            wk5Var.J.clear();
        }
        xj5Var.H = null;
    }

    public final void p(a37 a37Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(a37Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(a37Var);
    }

    public abstract void q();

    public final void r(vs3 vs3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            if (ts3Var.b == vs3Var) {
                copyOnWriteArrayList.remove(ts3Var);
            }
        }
    }

    public final void s(d37 d37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            c37 c37Var = (c37) it.next();
            if (c37Var.b == d37Var) {
                copyOnWriteArrayList.remove(c37Var);
            }
        }
    }

    public abstract void t(jw6 jw6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
