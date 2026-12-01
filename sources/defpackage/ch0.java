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
    public final ts3 d = new ts3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public zwb f;
    public uk8 g;
    public rb3 h;

    public abstract boolean a(iw6 iw6Var);

    public final jp b(y27 y27Var) {
        return new jp((CopyOnWriteArrayList) this.c.d, 0, y27Var, (byte) 9);
    }

    public abstract bx6 c(y27 y27Var, u07 u07Var, long j);

    public final void d(z27 z27Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(z27Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(z27 z27Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(z27Var);
        if (isEmpty) {
            g();
        }
    }

    public zwb h() {
        return null;
    }

    public abstract iw6 i();

    public boolean j() {
        return true;
    }

    public final void l(z27 z27Var, uk8 uk8Var, rb3 rb3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        u1f.f(z);
        this.g = uk8Var;
        this.h = rb3Var;
        zwb zwbVar = this.f;
        this.a.add(z27Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(z27Var);
            rb3Var.getClass();
            m(rb3Var);
        } else if (zwbVar != null) {
            f(z27Var);
            z27Var.a(this, zwbVar);
        }
    }

    public abstract void m(v7c v7cVar);

    public final void n(zwb zwbVar) {
        this.f = zwbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z27) obj).a(this, zwbVar);
        }
    }

    public void o(bx6 bx6Var) {
        vk5[] vk5VarArr;
        uk5[] uk5VarArr;
        wj5 wj5Var = (wj5) bx6Var;
        wj5Var.b.e.remove(wj5Var);
        for (vk5 vk5Var : wj5Var.K) {
            if (vk5Var.U) {
                for (uk5 uk5Var : vk5Var.M) {
                    uk5Var.l();
                    qs3 qs3Var = uk5Var.h;
                    if (qs3Var != null) {
                        qs3Var.c(uk5Var.e);
                        uk5Var.h = null;
                        uk5Var.g = null;
                    }
                }
            }
            sj5 sj5Var = vk5Var.d;
            int m = sj5Var.s.m();
            sc3 sc3Var = sj5Var.g;
            Uri b = sj5Var.e[m].b();
            rc3 rc3Var = (rc3) sc3Var.d.get(b);
            if (rc3Var != null) {
                HashMap hashMap = rc3Var.b;
                u1f.p(hashMap.containsKey(b));
                qc3 qc3Var = (qc3) hashMap.get(b);
                qc3Var.getClass();
                qc3Var.x = false;
            }
            sj5Var.o = null;
            vk5Var.s.g0(vk5Var);
            vk5Var.I.removeCallbacksAndMessages(null);
            vk5Var.Y = true;
            vk5Var.J.clear();
        }
        wj5Var.H = null;
    }

    public final void p(z27 z27Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(z27Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(z27Var);
    }

    public abstract void q();

    public final void r(us3 us3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ss3 ss3Var = (ss3) it.next();
            if (ss3Var.b == us3Var) {
                copyOnWriteArrayList.remove(ss3Var);
            }
        }
    }

    public final void s(c37 c37Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            b37 b37Var = (b37) it.next();
            if (b37Var.b == c37Var) {
                copyOnWriteArrayList.remove(b37Var);
            }
        }
    }

    public abstract void t(iw6 iw6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
