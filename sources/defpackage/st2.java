package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class st2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (rt2 rt2Var : this.i.values()) {
            rt2Var.a.d(rt2Var.b);
        }
    }

    @Override
    public final void g() {
        for (rt2 rt2Var : this.i.values()) {
            rt2Var.a.f(rt2Var.b);
        }
    }

    @Override
    public void k() {
        for (rt2 rt2Var : this.i.values()) {
            rt2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (rt2 rt2Var : hashMap.values()) {
            bi0 bi0Var = rt2Var.a;
            qt2 qt2Var = rt2Var.c;
            bi0Var.p(rt2Var.b);
            bi0Var.s(qt2Var);
            bi0Var.r(qt2Var);
        }
        hashMap.clear();
    }

    public abstract a67 u(Integer num, a67 a67Var);

    public abstract void x(Integer num, bi0 bi0Var, j2c j2cVar);

    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        m7f.f(!hashMap.containsKey(num));
        ?? r1 = new b67() {
            @Override
            public final void a(bi0 bi0Var2, j2c j2cVar) {
                st2.this.x(num, bi0Var2, j2cVar);
            }
        };
        qt2 qt2Var = new qt2(this, num);
        hashMap.put(num, new rt2(bi0Var, r1, qt2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = qt2Var;
        ((CopyOnWriteArrayList) bi0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = bi0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = qt2Var;
        copyOnWriteArrayList.add(obj2);
        dp8 dp8Var = this.g;
        dp8Var.getClass();
        gd3 gd3Var = this.h;
        gd3Var.getClass();
        bi0Var.l(r1, dp8Var, gd3Var);
        if (this.b.isEmpty()) {
            bi0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
