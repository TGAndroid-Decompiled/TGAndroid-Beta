package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class is2 extends sh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (hs2 hs2Var : this.i.values()) {
            hs2Var.a.d(hs2Var.b);
        }
    }

    @Override
    public final void g() {
        for (hs2 hs2Var : this.i.values()) {
            hs2Var.a.f(hs2Var.b);
        }
    }

    @Override
    public void k() {
        for (hs2 hs2Var : this.i.values()) {
            hs2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (hs2 hs2Var : hashMap.values()) {
            sh0 sh0Var = hs2Var.a;
            gs2 gs2Var = hs2Var.c;
            sh0Var.p(hs2Var.b);
            sh0Var.s(gs2Var);
            sh0Var.r(gs2Var);
        }
        hashMap.clear();
    }

    public abstract s17 u(Integer num, s17 s17Var);

    public abstract void x(Integer num, sh0 sh0Var, cvb cvbVar);

    public final void y(final Integer num, sh0 sh0Var) {
        HashMap hashMap = this.i;
        kze.f(!hashMap.containsKey(num));
        ?? r1 = new t17() {
            @Override
            public final void a(sh0 sh0Var2, cvb cvbVar) {
                is2.this.x(num, sh0Var2, cvbVar);
            }
        };
        gs2 gs2Var = new gs2(this, num);
        hashMap.put(num, new hs2(sh0Var, r1, gs2Var));
        Handler handler = this.j;
        handler.getClass();
        sh0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = gs2Var;
        ((CopyOnWriteArrayList) sh0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = sh0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = gs2Var;
        copyOnWriteArrayList.add(obj2);
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        tb3 tb3Var = this.h;
        tb3Var.getClass();
        sh0Var.l(r1, ti8Var, tb3Var);
        if (this.b.isEmpty()) {
            sh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
