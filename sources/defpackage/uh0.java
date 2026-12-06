package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class uh0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final cq c = new cq(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final tt3 d = new tt3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public uzb f;
    public cn8 g;
    public pc3 h;

    public abstract boolean a(tx6 tx6Var);

    public final cq b(j47 j47Var) {
        return new cq((CopyOnWriteArrayList) this.c.d, 0, j47Var, (byte) 9);
    }

    public abstract ly6 c(j47 j47Var, f27 f27Var, long j);

    public final void d(k47 k47Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(k47Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(k47 k47Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(k47Var);
        if (isEmpty) {
            g();
        }
    }

    public uzb h() {
        return null;
    }

    public abstract tx6 i();

    public boolean j() {
        return true;
    }

    public final void l(k47 k47Var, cn8 cn8Var, pc3 pc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        u4f.f(z);
        this.g = cn8Var;
        this.h = pc3Var;
        uzb uzbVar = this.f;
        this.a.add(k47Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(k47Var);
            pc3Var.getClass();
            m(pc3Var);
        } else if (uzbVar != null) {
            f(k47Var);
            k47Var.a(this, uzbVar);
        }
    }

    public abstract void m(nac nacVar);

    public final void n(uzb uzbVar) {
        this.f = uzbVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k47) obj).a(this, uzbVar);
        }
    }

    public void o(ly6 ly6Var) {
        em5[] em5VarArr;
        dm5[] dm5VarArr;
        fl5 fl5Var = (fl5) ly6Var;
        fl5Var.b.e.remove(fl5Var);
        for (em5 em5Var : fl5Var.K) {
            if (em5Var.U) {
                for (dm5 dm5Var : em5Var.M) {
                    dm5Var.l();
                    qt3 qt3Var = dm5Var.h;
                    if (qt3Var != null) {
                        qt3Var.c(dm5Var.e);
                        dm5Var.h = null;
                        dm5Var.g = null;
                    }
                }
            }
            cl5 cl5Var = em5Var.d;
            int m = cl5Var.s.m();
            rd3 rd3Var = cl5Var.g;
            Uri b = cl5Var.e[m].b();
            qd3 qd3Var = (qd3) rd3Var.d.get(b);
            if (qd3Var != null) {
                HashMap hashMap = qd3Var.b;
                u4f.p(hashMap.containsKey(b));
                pd3 pd3Var = (pd3) hashMap.get(b);
                pd3Var.getClass();
                pd3Var.x = false;
            }
            cl5Var.o = null;
            em5Var.s.f0(em5Var);
            em5Var.I.removeCallbacksAndMessages(null);
            em5Var.Y = true;
            em5Var.J.clear();
        }
        fl5Var.H = null;
    }

    public final void p(k47 k47Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(k47Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(k47Var);
    }

    public abstract void q();

    public final void r(ut3 ut3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            st3 st3Var = (st3) it.next();
            if (st3Var.b == ut3Var) {
                copyOnWriteArrayList.remove(st3Var);
            }
        }
    }

    public final void s(n47 n47Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            m47 m47Var = (m47) it.next();
            if (m47Var.b == n47Var) {
                copyOnWriteArrayList.remove(m47Var);
            }
        }
    }

    public abstract void t(tx6 tx6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
