package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class mr2 extends rg0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (lr2 lr2Var : this.i.values()) {
            lr2Var.a.d(lr2Var.b);
        }
    }

    @Override
    public final void g() {
        for (lr2 lr2Var : this.i.values()) {
            lr2Var.a.f(lr2Var.b);
        }
    }

    @Override
    public void k() {
        for (lr2 lr2Var : this.i.values()) {
            lr2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (lr2 lr2Var : hashMap.values()) {
            rg0 rg0Var = lr2Var.a;
            kr2 kr2Var = lr2Var.c;
            rg0Var.p(lr2Var.b);
            rg0Var.s(kr2Var);
            rg0Var.r(kr2Var);
        }
        hashMap.clear();
    }

    public abstract a27 u(Integer num, a27 a27Var);

    public abstract void x(Integer num, rg0 rg0Var, xvb xvbVar);

    public final void y(final Integer num, rg0 rg0Var) {
        HashMap hashMap = this.i;
        u0f.f(!hashMap.containsKey(num));
        ?? r1 = new b27() {
            @Override
            public final void a(rg0 rg0Var2, xvb xvbVar) {
                mr2.this.x(num, rg0Var2, xvbVar);
            }
        };
        kr2 kr2Var = new kr2(this, num);
        hashMap.put(num, new lr2(rg0Var, r1, kr2Var));
        Handler handler = this.j;
        handler.getClass();
        rg0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = kr2Var;
        ((CopyOnWriteArrayList) rg0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = rg0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = kr2Var;
        copyOnWriteArrayList.add(obj2);
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        xa3 xa3Var = this.h;
        xa3Var.getClass();
        rg0Var.l(r1, sj8Var, xa3Var);
        if (this.b.isEmpty()) {
            rg0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
