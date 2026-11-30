package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class rg0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final kp c = new kp(new CopyOnWriteArrayList(), 0, (Object) null, (byte) 9);
    public final wr3 d = new wr3(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public qub f;
    public ki8 g;
    public ua3 h;

    public abstract boolean a(ju6 ju6Var);

    public final kp b(z07 z07Var) {
        return new kp((CopyOnWriteArrayList) this.c.d, 0, z07Var, (byte) 9);
    }

    public abstract bv6 c(z07 z07Var, vy6 vy6Var, long j);

    public final void d(a17 a17Var) {
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(a17Var);
        if (!isEmpty && hashSet.isEmpty()) {
            e();
        }
    }

    public final void f(a17 a17Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(a17Var);
        if (isEmpty) {
            g();
        }
    }

    public qub h() {
        return null;
    }

    public abstract ju6 i();

    public boolean j() {
        return true;
    }

    public final void l(a17 a17Var, ki8 ki8Var, ua3 ua3Var) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        yye.f(z);
        this.g = ki8Var;
        this.h = ua3Var;
        qub qubVar = this.f;
        this.a.add(a17Var);
        if (this.e == null) {
            this.e = myLooper;
            this.b.add(a17Var);
            ua3Var.getClass();
            m(ua3Var);
        } else if (qubVar != null) {
            f(a17Var);
            a17Var.a(this, qubVar);
        }
    }

    public abstract void m(m5c m5cVar);

    public final void n(qub qubVar) {
        this.f = qubVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a17) obj).a(this, qubVar);
        }
    }

    public void o(bv6 bv6Var) {
        ui5[] ui5VarArr;
        ti5[] ti5VarArr;
        vh5 vh5Var = (vh5) bv6Var;
        vh5Var.b.e.remove(vh5Var);
        for (ui5 ui5Var : vh5Var.K) {
            if (ui5Var.U) {
                for (ti5 ti5Var : ui5Var.M) {
                    ti5Var.l();
                    tr3 tr3Var = ti5Var.h;
                    if (tr3Var != null) {
                        tr3Var.c(ti5Var.e);
                        ti5Var.h = null;
                        ti5Var.g = null;
                    }
                }
            }
            rh5 rh5Var = ui5Var.d;
            int m = rh5Var.s.m();
            vb3 vb3Var = rh5Var.g;
            Uri b = rh5Var.e[m].b();
            ub3 ub3Var = (ub3) vb3Var.d.get(b);
            if (ub3Var != null) {
                HashMap hashMap = ub3Var.b;
                yye.p(hashMap.containsKey(b));
                tb3 tb3Var = (tb3) hashMap.get(b);
                tb3Var.getClass();
                tb3Var.x = false;
            }
            rh5Var.o = null;
            ui5Var.s.g0(ui5Var);
            ui5Var.I.removeCallbacksAndMessages(null);
            ui5Var.Y = true;
            ui5Var.J.clear();
        }
        vh5Var.H = null;
    }

    public final void p(a17 a17Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(a17Var);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            q();
            return;
        }
        d(a17Var);
    }

    public abstract void q();

    public final void r(xr3 xr3Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            if (vr3Var.b == xr3Var) {
                copyOnWriteArrayList.remove(vr3Var);
            }
        }
    }

    public final void s(d17 d17Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            c17 c17Var = (c17) it.next();
            if (c17Var.b == d17Var) {
                copyOnWriteArrayList.remove(c17Var);
            }
        }
    }

    public abstract void t(ju6 ju6Var);

    public void e() {
    }

    public void g() {
    }

    public void k() {
    }
}
