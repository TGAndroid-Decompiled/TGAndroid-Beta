package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ct2 extends uh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (bt2 bt2Var : this.i.values()) {
            bt2Var.a.d(bt2Var.b);
        }
    }

    @Override
    public final void g() {
        for (bt2 bt2Var : this.i.values()) {
            bt2Var.a.f(bt2Var.b);
        }
    }

    @Override
    public void k() {
        for (bt2 bt2Var : this.i.values()) {
            bt2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (bt2 bt2Var : hashMap.values()) {
            uh0 uh0Var = bt2Var.a;
            at2 at2Var = bt2Var.c;
            uh0Var.p(bt2Var.b);
            uh0Var.s(at2Var);
            uh0Var.r(at2Var);
        }
        hashMap.clear();
    }

    public abstract j47 u(Integer num, j47 j47Var);

    public abstract void x(Integer num, uh0 uh0Var, uzb uzbVar);

    public final void y(final Integer num, uh0 uh0Var) {
        HashMap hashMap = this.i;
        u4f.f(!hashMap.containsKey(num));
        ?? r1 = new k47() {
            @Override
            public final void a(uh0 uh0Var2, uzb uzbVar) {
                ct2.this.x(num, uh0Var2, uzbVar);
            }
        };
        at2 at2Var = new at2(this, num);
        hashMap.put(num, new bt2(uh0Var, r1, at2Var));
        Handler handler = this.j;
        handler.getClass();
        uh0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = at2Var;
        ((CopyOnWriteArrayList) uh0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = uh0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = at2Var;
        copyOnWriteArrayList.add(obj2);
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        pc3 pc3Var = this.h;
        pc3Var.getClass();
        uh0Var.l(r1, cn8Var, pc3Var);
        if (this.b.isEmpty()) {
            uh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
