package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class sv2 extends kj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (rv2 rv2Var : this.i.values()) {
            rv2Var.a.d(rv2Var.b);
        }
    }

    @Override
    public final void g() {
        for (rv2 rv2Var : this.i.values()) {
            rv2Var.a.f(rv2Var.b);
        }
    }

    @Override
    public void k() {
        for (rv2 rv2Var : this.i.values()) {
            rv2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (rv2 rv2Var : hashMap.values()) {
            kj0 kj0Var = rv2Var.a;
            qv2 qv2Var = rv2Var.c;
            kj0Var.p(rv2Var.b);
            kj0Var.s(qv2Var);
            kj0Var.r(qv2Var);
        }
        hashMap.clear();
    }

    public abstract xc7 u(Integer num, xc7 xc7Var);

    public abstract void x(Integer num, kj0 kj0Var, awd awdVar);

    public final void y(final Integer num, kj0 kj0Var) {
        HashMap hashMap = this.i;
        i4h.f(!hashMap.containsKey(num));
        ?? r1 = new yc7() {
            @Override
            public final void a(kj0 kj0Var2, awd awdVar) {
                sv2.this.x(num, kj0Var2, awdVar);
            }
        };
        qv2 qv2Var = new qv2(this, num);
        hashMap.put(num, new rv2(kj0Var, r1, qv2Var));
        Handler handler = this.j;
        handler.getClass();
        kj0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = qv2Var;
        ((CopyOnWriteArrayList) kj0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = kj0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = qv2Var;
        copyOnWriteArrayList.add(obj2);
        ex8 ex8Var = this.g;
        ex8Var.getClass();
        qf3 qf3Var = this.h;
        qf3Var.getClass();
        kj0Var.l(r1, ex8Var, qf3Var);
        if (this.b.isEmpty()) {
            kj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
