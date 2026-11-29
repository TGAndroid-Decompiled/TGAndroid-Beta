package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class sh0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kq c = new kq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final us3 d = new us3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public cvb f;
    public ti8 g;
    public tb3 h;

    public abstract boolean a(dv6 dv6Var);

    public final kq b(s17 s17Var) {
        return new kq((CopyOnWriteArrayList) this.c.d, 0, s17Var, (byte) 9);
    }

    public abstract vv6 c(s17 s17Var, oz6 oz6Var, long j);

    public final void d(t17 t17Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(t17Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(t17 t17Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(t17Var);
        if (isEmpty) {
            g();
        }
    }

    public cvb h() {
        return null;
    }

    public abstract dv6 i();

    public boolean j() {
        return true;
    }

    public final void l(t17 t17Var, ti8 ti8Var, tb3 tb3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        kze.f(z);
        this.g = ti8Var;
        this.h = tb3Var;
        cvb cvbVar = this.f;
        this.a.add(t17Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(t17Var);
            tb3Var.getClass();
            m(tb3Var);
        } else if (cvbVar != null) {
            f(t17Var);
            t17Var.a(this, cvbVar);
        }
    }

    public abstract void m(w5c w5cVar);

    public final void n(cvb cvbVar) {
        this.f = cvbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t17) obj).a(this, cvbVar);
        }
    }

    public void o(vv6 vv6Var) {
        pj5[] pj5VarArr;
        oj5[] oj5VarArr;
        qi5 qi5Var = (qi5) vv6Var;
        qi5Var.b.e.remove(qi5Var);
        for (pj5 pj5Var : qi5Var.K) {
            if (pj5Var.U) {
                for (oj5 oj5Var : pj5Var.M) {
                    oj5Var.l();
                    rs3 rs3Var = oj5Var.h;
                    if (rs3Var != null) {
                        rs3Var.c(oj5Var.e);
                        oj5Var.h = null;
                        oj5Var.g = null;
                    }
                }
            }
            ni5 ni5Var = pj5Var.d;
            int m = ni5Var.s.m();
            uc3 uc3Var = ni5Var.g;
            Uri b = ni5Var.e[m].b();
            tc3 tc3Var = (tc3) uc3Var.d.get(b);
            if (tc3Var != null) {
                HashMap hashMap = tc3Var.b;
                kze.p(hashMap.containsKey(b));
                sc3 sc3Var = (sc3) hashMap.get(b);
                sc3Var.getClass();
                sc3Var.x = false;
            }
            ni5Var.o = null;
            pj5Var.s.c0(pj5Var);
            pj5Var.I.removeCallbacksAndMessages(null);
            pj5Var.Y = true;
            pj5Var.J.clear();
        }
        qi5Var.H = null;
    }

    public final void p(t17 t17Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(t17Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(t17Var);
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

    public final void s(w17 w17Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            v17 v17Var = (v17) it.next();
            if (v17Var.b == w17Var) {
                copyOnWriteArrayList.remove(v17Var);
            }
        }
    }

    public abstract void t(dv6 dv6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
