package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ri0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final wq c = new wq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 10);
    public final bv3 d = new bv3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public cne f;
    public uo8 g;
    public tc3 h;

    public abstract boolean a(nz6 nz6Var);

    public final wq b(a67 a67Var) {
        return new wq((CopyOnWriteArrayList) this.c.d, 0, a67Var, (byte) 10);
    }

    public abstract f07 c(a67 a67Var, bl2 bl2Var, long j);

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

    public cne h() {
        return null;
    }

    public abstract nz6 i();

    public boolean j() {
        return true;
    }

    public final void l(b67 b67Var, uo8 uo8Var, tc3 tc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        this.g = uo8Var;
        this.h = tc3Var;
        cne cneVar = this.f;
        this.a.add(b67Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(b67Var);
            tc3Var.getClass();
            m(tc3Var);
        } else if (cneVar != null) {
            f(b67Var);
            b67Var.a(this, cneVar);
        }
    }

    public abstract void m(yxe yxeVar);

    public final void n(cne cneVar) {
        this.f = cneVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((b67) obj).a(this, cneVar);
        }
    }

    public void o(f07 f07Var) {
        io5[] io5VarArr;
        ho5[] ho5VarArr;
        jn5 jn5Var = (jn5) f07Var;
        jn5Var.b.e.remove(jn5Var);
        for (io5 io5Var : jn5Var.N) {
            if (io5Var.X) {
                for (ho5 ho5Var : io5Var.P) {
                    ho5Var.l();
                    yu3 yu3Var = ho5Var.h;
                    if (yu3Var != null) {
                        yu3Var.c(ho5Var.e);
                        ho5Var.h = null;
                        ho5Var.g = null;
                    }
                }
            }
            gn5 gn5Var = io5Var.d;
            int m = gn5Var.s.m();
            ee3 ee3Var = gn5Var.g;
            Uri b = gn5Var.e[m].b();
            de3 de3Var = (de3) ee3Var.d.get(b);
            if (de3Var != null) {
                HashMap hashMap = de3Var.b;
                evh.q(hashMap.containsKey(b));
                ce3 ce3Var = (ce3) hashMap.get(b);
                ce3Var.getClass();
                ce3Var.x = false;
            }
            gn5Var.o = null;
            io5Var.s.Y(io5Var);
            io5Var.L.removeCallbacksAndMessages(null);
            io5Var.b0 = true;
            io5Var.M.clear();
        }
        jn5Var.K = null;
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

    public final void r(cv3 cv3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            if (av3Var.b == cv3Var) {
                copyOnWriteArrayList.remove(av3Var);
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

    public abstract void t(nz6 nz6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
