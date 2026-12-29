package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class et2 extends ri0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (dt2 dt2Var : this.i.values()) {
            dt2Var.a.d(dt2Var.b);
        }
    }

    @Override
    public final void g() {
        for (dt2 dt2Var : this.i.values()) {
            dt2Var.a.f(dt2Var.b);
        }
    }

    @Override
    public void k() {
        for (dt2 dt2Var : this.i.values()) {
            dt2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (dt2 dt2Var : hashMap.values()) {
            ri0 ri0Var = dt2Var.a;
            ct2 ct2Var = dt2Var.c;
            ri0Var.p(dt2Var.b);
            ri0Var.s(ct2Var);
            ri0Var.r(ct2Var);
        }
        hashMap.clear();
    }

    public abstract h77 u(Integer num, h77 h77Var);

    public abstract void x(Integer num, ri0 ri0Var, dqe dqeVar);

    public final void y(final Integer num, ri0 ri0Var) {
        HashMap hashMap = this.i;
        wyh.f(!hashMap.containsKey(num));
        ?? r1 = new i77() {
            @Override
            public final void a(ri0 ri0Var2, dqe dqeVar) {
                et2.this.x(num, ri0Var2, dqeVar);
            }
        };
        ct2 ct2Var = new ct2(this, num);
        hashMap.put(num, new dt2(ri0Var, r1, ct2Var));
        Handler handler = this.j;
        handler.getClass();
        ri0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ct2Var;
        ((CopyOnWriteArrayList) ri0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ri0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ct2Var;
        copyOnWriteArrayList.add(obj2);
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        ri0Var.l(r1, mq8Var, uc3Var);
        if (this.b.isEmpty()) {
            ri0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
