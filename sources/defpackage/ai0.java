package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ai0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jq c = new jq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final xt3 d = new xt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public o0c f;
    public jo8 g;
    public uc3 h;

    public abstract boolean a(yy6 yy6Var);

    public final jq b(n57 n57Var) {
        return new jq((CopyOnWriteArrayList) this.c.d, 0, n57Var, (byte) 9);
    }

    public abstract qz6 c(n57 n57Var, j37 j37Var, long j);

    public final void d(o57 o57Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(o57Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(o57 o57Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(o57Var);
        if (isEmpty) {
            g();
        }
    }

    public o0c h() {
        return null;
    }

    public abstract yy6 i();

    public boolean j() {
        return true;
    }

    public final void l(o57 o57Var, jo8 jo8Var, uc3 uc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
        this.g = jo8Var;
        this.h = uc3Var;
        o0c o0cVar = this.f;
        this.a.add(o57Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(o57Var);
            uc3Var.getClass();
            m(uc3Var);
        } else if (o0cVar != null) {
            f(o57Var);
            o57Var.a(this, o0cVar);
        }
    }

    public abstract void m(hbc hbcVar);

    public final void n(o0c o0cVar) {
        this.f = o0cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o57) obj).a(this, o0cVar);
        }
    }

    public void o(qz6 qz6Var) {
        in5[] in5VarArr;
        hn5[] hn5VarArr;
        jm5 jm5Var = (jm5) qz6Var;
        jm5Var.b.e.remove(jm5Var);
        for (in5 in5Var : jm5Var.K) {
            if (in5Var.U) {
                for (hn5 hn5Var : in5Var.M) {
                    hn5Var.l();
                    ut3 ut3Var = hn5Var.h;
                    if (ut3Var != null) {
                        ut3Var.c(hn5Var.e);
                        hn5Var.h = null;
                        hn5Var.g = null;
                    }
                }
            }
            gm5 gm5Var = in5Var.d;
            int m = gm5Var.s.m();
            wd3 wd3Var = gm5Var.g;
            Uri b = gm5Var.e[m].b();
            vd3 vd3Var = (vd3) wd3Var.d.get(b);
            if (vd3Var != null) {
                HashMap hashMap = vd3Var.b;
                p5f.p(hashMap.containsKey(b));
                ud3 ud3Var = (ud3) hashMap.get(b);
                ud3Var.getClass();
                ud3Var.x = false;
            }
            gm5Var.o = null;
            in5Var.s.h0(in5Var);
            in5Var.I.removeCallbacksAndMessages(null);
            in5Var.Y = true;
            in5Var.J.clear();
        }
        jm5Var.H = null;
    }

    public final void p(o57 o57Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(o57Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(o57Var);
    }

    public abstract void q();

    public final void r(yt3 yt3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            if (wt3Var.b == yt3Var) {
                copyOnWriteArrayList.remove(wt3Var);
            }
        }
    }

    public final void s(r57 r57Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            q57 q57Var = (q57) it.next();
            if (q57Var.b == r57Var) {
                copyOnWriteArrayList.remove(q57Var);
            }
        }
    }

    public abstract void t(yy6 yy6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
