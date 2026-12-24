package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class qt2 extends bi0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (pt2 pt2Var : this.i.values()) {
            pt2Var.a.d(pt2Var.b);
        }
    }

    @Override
    public final void g() {
        for (pt2 pt2Var : this.i.values()) {
            pt2Var.a.f(pt2Var.b);
        }
    }

    @Override
    public void k() {
        for (pt2 pt2Var : this.i.values()) {
            pt2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (pt2 pt2Var : hashMap.values()) {
            bi0 bi0Var = pt2Var.a;
            ot2 ot2Var = pt2Var.c;
            bi0Var.p(pt2Var.b);
            bi0Var.s(ot2Var);
            bi0Var.r(ot2Var);
        }
        hashMap.clear();
    }

    public abstract f77 u(Integer num, f77 f77Var);

    public abstract void x(Integer num, bi0 bi0Var, y4c y4cVar);

    public final void y(final Integer num, bi0 bi0Var) {
        HashMap hashMap = this.i;
        vaf.f(!hashMap.containsKey(num));
        ?? r1 = new g77() {
            @Override
            public final void a(bi0 bi0Var2, y4c y4cVar) {
                qt2.this.x(num, bi0Var2, y4cVar);
            }
        };
        ot2 ot2Var = new ot2(this, num);
        hashMap.put(num, new pt2(bi0Var, r1, ot2Var));
        Handler handler = this.j;
        handler.getClass();
        bi0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ot2Var;
        ((CopyOnWriteArrayList) bi0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = bi0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ot2Var;
        copyOnWriteArrayList.add(obj2);
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        bd3 bd3Var = this.h;
        bd3Var.getClass();
        bi0Var.l(r1, vq8Var, bd3Var);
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
