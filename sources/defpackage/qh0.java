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
    public final ot3 d = new ot3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public wxb f;
    public ol8 g;
    public lc3 h;

    public abstract boolean a(dx6 dx6Var);

    public final xp b(t37 t37Var) {
        return new xp((CopyOnWriteArrayList) this.c.d, 0, t37Var, (byte) 9);
    }

    public abstract vx6 c(t37 t37Var, p17 p17Var, long j);

    public final void d(u37 u37Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(u37Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(u37 u37Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(u37Var);
        if (isEmpty) {
            g();
        }
    }

    public wxb h() {
        return null;
    }

    public abstract dx6 i();

    public boolean j() {
        return true;
    }

    public final void l(u37 u37Var, ol8 ol8Var, lc3 lc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        this.g = ol8Var;
        this.h = lc3Var;
        wxb wxbVar = this.f;
        this.a.add(u37Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(u37Var);
            lc3Var.getClass();
            m(lc3Var);
        } else if (wxbVar != null) {
            f(u37Var);
            u37Var.a(this, wxbVar);
        }
    }

    public abstract void m(t8c t8cVar);

    public final void n(wxb wxbVar) {
        this.f = wxbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u37) obj).a(this, wxbVar);
        }
    }

    public void o(vx6 vx6Var) {
        rl5[] rl5VarArr;
        ql5[] ql5VarArr;
        sk5 sk5Var = (sk5) vx6Var;
        sk5Var.b.e.remove(sk5Var);
        for (rl5 rl5Var : sk5Var.K) {
            if (rl5Var.U) {
                for (ql5 ql5Var : rl5Var.M) {
                    ql5Var.l();
                    lt3 lt3Var = ql5Var.h;
                    if (lt3Var != null) {
                        lt3Var.c(ql5Var.e);
                        ql5Var.h = null;
                        ql5Var.g = null;
                    }
                }
            }
            ok5 ok5Var = rl5Var.d;
            int m = ok5Var.s.m();
            md3 md3Var = ok5Var.g;
            Uri b = ok5Var.e[m].b();
            ld3 ld3Var = (ld3) md3Var.d.get(b);
            if (ld3Var != null) {
                HashMap hashMap = ld3Var.b;
                v2f.p(hashMap.containsKey(b));
                kd3 kd3Var = (kd3) hashMap.get(b);
                kd3Var.getClass();
                kd3Var.x = false;
            }
            ok5Var.o = null;
            rl5Var.s.h0(rl5Var);
            rl5Var.I.removeCallbacksAndMessages(null);
            rl5Var.Y = true;
            rl5Var.J.clear();
        }
        sk5Var.H = null;
    }

    public final void p(u37 u37Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(u37Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(u37Var);
    }

    public abstract void q();

    public final void r(pt3 pt3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            if (nt3Var.b == pt3Var) {
                copyOnWriteArrayList.remove(nt3Var);
            }
        }
    }

    public final void s(x37 x37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            w37 w37Var = (w37) it.next();
            if (w37Var.b == x37Var) {
                copyOnWriteArrayList.remove(w37Var);
            }
        }
    }

    public abstract void t(dx6 dx6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
