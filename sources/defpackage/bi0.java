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
    public final jq c = new jq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final vt3 d = new vt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public j0c f;
    public zn8 g;
    public sc3 h;

    public abstract boolean a(my6 my6Var);

    public final jq b(b57 b57Var) {
        return new jq((CopyOnWriteArrayList) this.c.d, 0, b57Var, (byte) 9);
    }

    public abstract ez6 c(b57 b57Var, x27 x27Var, long j);

    public final void d(c57 c57Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(c57Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(c57 c57Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(c57Var);
        if (isEmpty) {
            g();
        }
    }

    public j0c h() {
        return null;
    }

    public abstract my6 i();

    public boolean j() {
        return true;
    }

    public final void l(c57 c57Var, zn8 zn8Var, sc3 sc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        g5f.f(z);
        this.g = zn8Var;
        this.h = sc3Var;
        j0c j0cVar = this.f;
        this.a.add(c57Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(c57Var);
            sc3Var.getClass();
            m(sc3Var);
        } else if (j0cVar != null) {
            f(c57Var);
            c57Var.a(this, j0cVar);
        }
    }

    public abstract void m(bbc bbcVar);

    public final void n(j0c j0cVar) {
        this.f = j0cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c57) obj).a(this, j0cVar);
        }
    }

    public void o(ez6 ez6Var) {
        hn5[] hn5VarArr;
        gn5[] gn5VarArr;
        im5 im5Var = (im5) ez6Var;
        im5Var.b.e.remove(im5Var);
        for (hn5 hn5Var : im5Var.K) {
            if (hn5Var.U) {
                for (gn5 gn5Var : hn5Var.M) {
                    gn5Var.l();
                    st3 st3Var = gn5Var.h;
                    if (st3Var != null) {
                        st3Var.c(gn5Var.e);
                        gn5Var.h = null;
                        gn5Var.g = null;
                    }
                }
            }
            fm5 fm5Var = hn5Var.d;
            int m = fm5Var.s.m();
            ud3 ud3Var = fm5Var.g;
            Uri b = fm5Var.e[m].b();
            td3 td3Var = (td3) ud3Var.d.get(b);
            if (td3Var != null) {
                HashMap hashMap = td3Var.b;
                g5f.p(hashMap.containsKey(b));
                sd3 sd3Var = (sd3) hashMap.get(b);
                sd3Var.getClass();
                sd3Var.x = false;
            }
            fm5Var.o = null;
            hn5Var.s.e0(hn5Var);
            hn5Var.I.removeCallbacksAndMessages(null);
            hn5Var.Y = true;
            hn5Var.J.clear();
        }
        im5Var.H = null;
    }

    public final void p(c57 c57Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(c57Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(c57Var);
    }

    public abstract void q();

    public final void r(wt3 wt3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            if (ut3Var.b == wt3Var) {
                copyOnWriteArrayList.remove(ut3Var);
            }
        }
    }

    public final void s(f57 f57Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            e57 e57Var = (e57) it.next();
            if (e57Var.b == f57Var) {
                copyOnWriteArrayList.remove(e57Var);
            }
        }
    }

    public abstract void t(my6 my6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
