package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ph0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final wp c = new wp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final nt3 d = new nt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public wxb f;
    public nl8 g;
    public kc3 h;

    public abstract boolean a(bx6 bx6Var);

    public final wp b(r37 r37Var) {
        return new wp((CopyOnWriteArrayList) this.c.d, 0, r37Var, (byte) 9);
    }

    public abstract tx6 c(r37 r37Var, n17 n17Var, long j);

    public final void d(s37 s37Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(s37Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(s37 s37Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(s37Var);
        if (isEmpty) {
            g();
        }
    }

    public wxb h() {
        return null;
    }

    public abstract bx6 i();

    public boolean j() {
        return true;
    }

    public final void l(s37 s37Var, nl8 nl8Var, kc3 kc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        this.g = nl8Var;
        this.h = kc3Var;
        wxb wxbVar = this.f;
        this.a.add(s37Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(s37Var);
            kc3Var.getClass();
            m(kc3Var);
        } else if (wxbVar != null) {
            f(s37Var);
            s37Var.a(this, wxbVar);
        }
    }

    public abstract void m(s8c s8cVar);

    public final void n(wxb wxbVar) {
        this.f = wxbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s37) obj).a(this, wxbVar);
        }
    }

    public void o(tx6 tx6Var) {
        pl5[] pl5VarArr;
        ol5[] ol5VarArr;
        qk5 qk5Var = (qk5) tx6Var;
        qk5Var.b.e.remove(qk5Var);
        for (pl5 pl5Var : qk5Var.K) {
            if (pl5Var.U) {
                for (ol5 ol5Var : pl5Var.M) {
                    ol5Var.l();
                    kt3 kt3Var = ol5Var.h;
                    if (kt3Var != null) {
                        kt3Var.c(ol5Var.e);
                        ol5Var.h = null;
                        ol5Var.g = null;
                    }
                }
            }
            mk5 mk5Var = pl5Var.d;
            int m = mk5Var.s.m();
            ld3 ld3Var = mk5Var.g;
            Uri b = mk5Var.e[m].b();
            kd3 kd3Var = (kd3) ld3Var.d.get(b);
            if (kd3Var != null) {
                HashMap hashMap = kd3Var.b;
                v2f.p(hashMap.containsKey(b));
                jd3 jd3Var = (jd3) hashMap.get(b);
                jd3Var.getClass();
                jd3Var.x = false;
            }
            mk5Var.o = null;
            pl5Var.s.h0(pl5Var);
            pl5Var.I.removeCallbacksAndMessages(null);
            pl5Var.Y = true;
            pl5Var.J.clear();
        }
        qk5Var.H = null;
    }

    public final void p(s37 s37Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(s37Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(s37Var);
    }

    public abstract void q();

    public final void r(ot3 ot3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            if (mt3Var.b == ot3Var) {
                copyOnWriteArrayList.remove(mt3Var);
            }
        }
    }

    public final void s(v37 v37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            u37 u37Var = (u37) it.next();
            if (u37Var.b == v37Var) {
                copyOnWriteArrayList.remove(u37Var);
            }
        }
    }

    public abstract void t(bx6 bx6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
