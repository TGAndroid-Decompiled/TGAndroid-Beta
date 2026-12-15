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
    public final ju3 d = new ju3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public a2c f;
    public zo8 g;
    public gd3 h;

    public abstract boolean a(hz6 hz6Var);

    public final kq b(w57 w57Var) {
        return new kq((CopyOnWriteArrayList) this.c.d, 0, w57Var, (byte) 9);
    }

    public abstract zz6 c(w57 w57Var, s37 s37Var, long j);

    public final void d(x57 x57Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(x57Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(x57 x57Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(x57Var);
        if (isEmpty) {
            g();
        }
    }

    public a2c h() {
        return null;
    }

    public abstract hz6 i();

    public boolean j() {
        return true;
    }

    public final void l(x57 x57Var, zo8 zo8Var, gd3 gd3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        a7f.f(z);
        this.g = zo8Var;
        this.h = gd3Var;
        a2c a2cVar = this.f;
        this.a.add(x57Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(x57Var);
            gd3Var.getClass();
            m(gd3Var);
        } else if (a2cVar != null) {
            f(x57Var);
            x57Var.a(this, a2cVar);
        }
    }

    public abstract void m(ucc uccVar);

    public final void n(a2c a2cVar) {
        this.f = a2cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x57) obj).a(this, a2cVar);
        }
    }

    public void o(zz6 zz6Var) {
        co5[] co5VarArr;
        bo5[] bo5VarArr;
        dn5 dn5Var = (dn5) zz6Var;
        dn5Var.b.e.remove(dn5Var);
        for (co5 co5Var : dn5Var.K) {
            if (co5Var.U) {
                for (bo5 bo5Var : co5Var.M) {
                    bo5Var.l();
                    gu3 gu3Var = bo5Var.h;
                    if (gu3Var != null) {
                        gu3Var.c(bo5Var.e);
                        bo5Var.h = null;
                        bo5Var.g = null;
                    }
                }
            }
            an5 an5Var = co5Var.d;
            int m = an5Var.s.m();
            ie3 ie3Var = an5Var.g;
            Uri b = an5Var.e[m].b();
            he3 he3Var = (he3) ie3Var.d.get(b);
            if (he3Var != null) {
                HashMap hashMap = he3Var.b;
                a7f.p(hashMap.containsKey(b));
                ge3 ge3Var = (ge3) hashMap.get(b);
                ge3Var.getClass();
                ge3Var.x = false;
            }
            an5Var.o = null;
            co5Var.s.d0(co5Var);
            co5Var.I.removeCallbacksAndMessages(null);
            co5Var.Y = true;
            co5Var.J.clear();
        }
        dn5Var.H = null;
    }

    public final void p(x57 x57Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(x57Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(x57Var);
    }

    public abstract void q();

    public final void r(ku3 ku3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            if (iu3Var.b == ku3Var) {
                copyOnWriteArrayList.remove(iu3Var);
            }
        }
    }

    public final void s(a67 a67Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            z57 z57Var = (z57) it.next();
            if (z57Var.b == a67Var) {
                copyOnWriteArrayList.remove(z57Var);
            }
        }
    }

    public abstract void t(hz6 hz6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
