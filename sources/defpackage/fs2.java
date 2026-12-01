package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class fs2 extends ch0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (es2 es2Var : this.i.values()) {
            es2Var.a.d(es2Var.b);
        }
    }

    @Override
    public final void g() {
        for (es2 es2Var : this.i.values()) {
            es2Var.a.f(es2Var.b);
        }
    }

    @Override
    public void k() {
        for (es2 es2Var : this.i.values()) {
            es2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (es2 es2Var : hashMap.values()) {
            ch0 ch0Var = es2Var.a;
            ds2 ds2Var = es2Var.c;
            ch0Var.p(es2Var.b);
            ch0Var.s(ds2Var);
            ch0Var.r(ds2Var);
        }
        hashMap.clear();
    }

    public abstract y27 u(Integer num, y27 y27Var);

    public abstract void x(Integer num, ch0 ch0Var, zwb zwbVar);

    public final void y(final Integer num, ch0 ch0Var) {
        HashMap hashMap = this.i;
        u1f.f(!hashMap.containsKey(num));
        ?? r1 = new z27() {
            @Override
            public final void a(ch0 ch0Var2, zwb zwbVar) {
                fs2.this.x(num, ch0Var2, zwbVar);
            }
        };
        ds2 ds2Var = new ds2(this, num);
        hashMap.put(num, new es2(ch0Var, r1, ds2Var));
        Handler handler = this.j;
        handler.getClass();
        ch0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ds2Var;
        ((CopyOnWriteArrayList) ch0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ch0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ds2Var;
        copyOnWriteArrayList.add(obj2);
        uk8 uk8Var = this.g;
        uk8Var.getClass();
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        ch0Var.l(r1, uk8Var, rb3Var);
        if (this.b.isEmpty()) {
            ch0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
