package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class dt2 extends ri0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (ct2 ct2Var : this.i.values()) {
            ct2Var.a.d(ct2Var.b);
        }
    }

    @Override
    public final void g() {
        for (ct2 ct2Var : this.i.values()) {
            ct2Var.a.f(ct2Var.b);
        }
    }

    @Override
    public void k() {
        for (ct2 ct2Var : this.i.values()) {
            ct2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (ct2 ct2Var : hashMap.values()) {
            ri0 ri0Var = ct2Var.a;
            bt2 bt2Var = ct2Var.c;
            ri0Var.p(ct2Var.b);
            ri0Var.s(bt2Var);
            ri0Var.r(bt2Var);
        }
        hashMap.clear();
    }

    public abstract a67 u(Integer num, a67 a67Var);

    public abstract void x(Integer num, ri0 ri0Var, cne cneVar);

    public final void y(final Integer num, ri0 ri0Var) {
        HashMap hashMap = this.i;
        evh.f(!hashMap.containsKey(num));
        ?? r1 = new b67() {
            @Override
            public final void a(ri0 ri0Var2, cne cneVar) {
                dt2.this.x(num, ri0Var2, cneVar);
            }
        };
        bt2 bt2Var = new bt2(this, num);
        hashMap.put(num, new ct2(ri0Var, r1, bt2Var));
        Handler handler = this.j;
        handler.getClass();
        ri0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = bt2Var;
        ((CopyOnWriteArrayList) ri0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ri0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = bt2Var;
        copyOnWriteArrayList.add(obj2);
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        tc3 tc3Var = this.h;
        tc3Var.getClass();
        ri0Var.l(r1, uo8Var, tc3Var);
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
