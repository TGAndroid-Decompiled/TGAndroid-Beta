package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class aw2 extends nj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (zv2 zv2Var : this.i.values()) {
            zv2Var.a.d(zv2Var.b);
        }
    }

    @Override
    public final void g() {
        for (zv2 zv2Var : this.i.values()) {
            zv2Var.a.f(zv2Var.b);
        }
    }

    @Override
    public void k() {
        for (zv2 zv2Var : this.i.values()) {
            zv2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (zv2 zv2Var : hashMap.values()) {
            nj0 nj0Var = zv2Var.a;
            yv2 yv2Var = zv2Var.c;
            nj0Var.p(zv2Var.b);
            nj0Var.s(yv2Var);
            nj0Var.r(yv2Var);
        }
        hashMap.clear();
    }

    public abstract fd7 u(Integer num, fd7 fd7Var);

    public abstract void x(Integer num, nj0 nj0Var, wcc wccVar);

    public final void y(final Integer num, nj0 nj0Var) {
        HashMap hashMap = this.i;
        alf.f(!hashMap.containsKey(num));
        ?? r1 = new gd7() {
            @Override
            public final void a(nj0 nj0Var2, wcc wccVar) {
                aw2.this.x(num, nj0Var2, wccVar);
            }
        };
        yv2 yv2Var = new yv2(this, num);
        hashMap.put(num, new zv2(nj0Var, r1, yv2Var));
        Handler handler = this.j;
        handler.getClass();
        nj0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = yv2Var;
        ((CopyOnWriteArrayList) nj0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = nj0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = yv2Var;
        copyOnWriteArrayList.add(obj2);
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        yf3 yf3Var = this.h;
        yf3Var.getClass();
        nj0Var.l(r1, jx8Var, yf3Var);
        if (this.b.isEmpty()) {
            nj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
