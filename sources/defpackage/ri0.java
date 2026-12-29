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
    public final cv3 d = new cv3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public dqe f;
    public mq8 g;
    public uc3 h;

    public abstract boolean a(u07 u07Var);

    public final wq b(h77 h77Var) {
        return new wq((CopyOnWriteArrayList) this.c.d, 0, h77Var, (byte) 10);
    }

    public abstract m17 c(h77 h77Var, cl2 cl2Var, long j);

    public final void d(i77 i77Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(i77Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(i77 i77Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(i77Var);
        if (isEmpty) {
            g();
        }
    }

    public dqe h() {
        return null;
    }

    public abstract u07 i();

    public boolean j() {
        return true;
    }

    public final void l(i77 i77Var, mq8 mq8Var, uc3 uc3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        this.g = mq8Var;
        this.h = uc3Var;
        dqe dqeVar = this.f;
        this.a.add(i77Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(i77Var);
            uc3Var.getClass();
            m(uc3Var);
        } else if (dqeVar != null) {
            f(i77Var);
            i77Var.a(this, dqeVar);
        }
    }

    public abstract void m(b1f b1fVar);

    public final void n(dqe dqeVar) {
        this.f = dqeVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i77) obj).a(this, dqeVar);
        }
    }

    public void o(m17 m17Var) {
        ko5[] ko5VarArr;
        jo5[] jo5VarArr;
        ln5 ln5Var = (ln5) m17Var;
        ln5Var.b.e.remove(ln5Var);
        for (ko5 ko5Var : ln5Var.N) {
            if (ko5Var.X) {
                for (jo5 jo5Var : ko5Var.P) {
                    jo5Var.l();
                    zu3 zu3Var = jo5Var.h;
                    if (zu3Var != null) {
                        zu3Var.c(jo5Var.e);
                        jo5Var.h = null;
                        jo5Var.g = null;
                    }
                }
            }
            in5 in5Var = ko5Var.d;
            int m = in5Var.s.m();
            fe3 fe3Var = in5Var.g;
            Uri b = in5Var.e[m].b();
            ee3 ee3Var = (ee3) fe3Var.d.get(b);
            if (ee3Var != null) {
                HashMap hashMap = ee3Var.b;
                wyh.q(hashMap.containsKey(b));
                de3 de3Var = (de3) hashMap.get(b);
                de3Var.getClass();
                de3Var.x = false;
            }
            in5Var.o = null;
            ko5Var.s.Y(ko5Var);
            ko5Var.L.removeCallbacksAndMessages(null);
            ko5Var.b0 = true;
            ko5Var.M.clear();
        }
        ln5Var.K = null;
    }

    public final void p(i77 i77Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(i77Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(i77Var);
    }

    public abstract void q();

    public final void r(dv3 dv3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            if (bv3Var.b == dv3Var) {
                copyOnWriteArrayList.remove(bv3Var);
            }
        }
    }

    public final void s(l77 l77Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            k77 k77Var = (k77) it.next();
            if (k77Var.b == l77Var) {
                copyOnWriteArrayList.remove(k77Var);
            }
        }
    }

    public abstract void t(u07 u07Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
