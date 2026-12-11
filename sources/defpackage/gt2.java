package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class gt2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (ft2 ft2Var : this.i.values()) {
            ft2Var.a.d(ft2Var.b);
        }
    }

    @Override
    public final void g() {
        for (ft2 ft2Var : this.i.values()) {
            ft2Var.a.f(ft2Var.b);
        }
    }

    @Override
    public void k() {
        for (ft2 ft2Var : this.i.values()) {
            ft2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (ft2 ft2Var : hashMap.values()) {
            bi0 bi0Var = ft2Var.a;
            et2 et2Var = ft2Var.c;
            bi0Var.p(ft2Var.b);
            bi0Var.s(et2Var);
            bi0Var.r(et2Var);
        }
        hashMap.clear();
    }

    public abstract b57 u(Integer num, b57 b57Var);

    public abstract void x(Integer num, bi0 bi0Var, j0c j0cVar);

    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        g5f.f(!hashMap.containsKey(num));
        ?? r1 = new c57() {
            @Override
            public final void a(bi0 bi0Var2, j0c j0cVar) {
                gt2.this.x(num, bi0Var2, j0cVar);
            }
        };
        et2 et2Var = new et2(this, num);
        hashMap.put(num, new ft2(bi0Var, r1, et2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = et2Var;
        ((CopyOnWriteArrayList) bi0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = bi0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = et2Var;
        copyOnWriteArrayList.add(obj2);
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        sc3 sc3Var = this.h;
        sc3Var.getClass();
        bi0Var.l(r1, zn8Var, sc3Var);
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
