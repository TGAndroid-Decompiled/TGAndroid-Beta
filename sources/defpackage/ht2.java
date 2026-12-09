package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ht2 extends ai0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (gt2 gt2Var : this.i.values()) {
            gt2Var.a.d(gt2Var.b);
        }
    }

    @Override
    public final void g() {
        for (gt2 gt2Var : this.i.values()) {
            gt2Var.a.f(gt2Var.b);
        }
    }

    @Override
    public void k() {
        for (gt2 gt2Var : this.i.values()) {
            gt2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (gt2 gt2Var : hashMap.values()) {
            ai0 ai0Var = gt2Var.a;
            ft2 ft2Var = gt2Var.c;
            ai0Var.p(gt2Var.b);
            ai0Var.s(ft2Var);
            ai0Var.r(ft2Var);
        }
        hashMap.clear();
    }

    public abstract n57 u(Integer num, n57 n57Var);

    public abstract void x(Integer num, ai0 ai0Var, o0c o0cVar);

    public final void y(final Integer num, ai0 ai0Var) {
        HashMap hashMap = this.i;
        p5f.f(!hashMap.containsKey(num));
        ?? r1 = new o57() {
            @Override
            public final void a(ai0 ai0Var2, o0c o0cVar) {
                ht2.this.x(num, ai0Var2, o0cVar);
            }
        };
        ft2 ft2Var = new ft2(this, num);
        hashMap.put(num, new gt2(ai0Var, r1, ft2Var));
        Handler handler = this.j;
        handler.getClass();
        ai0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ft2Var;
        ((CopyOnWriteArrayList) ai0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ai0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ft2Var;
        copyOnWriteArrayList.add(obj2);
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        uc3 uc3Var = this.h;
        uc3Var.getClass();
        ai0Var.l(r1, jo8Var, uc3Var);
        if (this.b.isEmpty()) {
            ai0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
