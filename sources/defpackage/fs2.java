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

    public abstract z27 u(Integer num, z27 z27Var);

    public abstract void x(Integer num, ch0 ch0Var, cxb cxbVar);

    public final void y(final Integer num, ch0 ch0Var) {
        HashMap hashMap = this.i;
        x1f.f(!hashMap.containsKey(num));
        ?? r1 = new a37() {
            @Override
            public final void a(ch0 ch0Var2, cxb cxbVar) {
                fs2.this.x(num, ch0Var2, cxbVar);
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
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        rb3 rb3Var = this.h;
        rb3Var.getClass();
        ch0Var.l(r1, wk8Var, rb3Var);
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
