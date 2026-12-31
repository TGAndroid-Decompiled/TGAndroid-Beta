package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class or2 extends li0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (nr2 nr2Var : this.i.values()) {
            nr2Var.a.d(nr2Var.b);
        }
    }

    @Override
    public final void g() {
        for (nr2 nr2Var : this.i.values()) {
            nr2Var.a.f(nr2Var.b);
        }
    }

    @Override
    public void k() {
        for (nr2 nr2Var : this.i.values()) {
            nr2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (nr2 nr2Var : hashMap.values()) {
            li0 li0Var = nr2Var.a;
            mr2 mr2Var = nr2Var.c;
            li0Var.p(nr2Var.b);
            li0Var.s(mr2Var);
            li0Var.r(mr2Var);
        }
        hashMap.clear();
    }

    public abstract k37 u(Integer num, k37 k37Var);

    public abstract void x(Integer num, li0 li0Var, zye zyeVar);

    public final void y(final Integer num, li0 li0Var) {
        HashMap hashMap = this.i;
        a7i.f(!hashMap.containsKey(num));
        ?? r1 = new l37() {
            @Override
            public final void a(li0 li0Var2, zye zyeVar) {
                or2.this.x(num, li0Var2, zyeVar);
            }
        };
        mr2 mr2Var = new mr2(this, num);
        hashMap.put(num, new nr2(li0Var, r1, mr2Var));
        Handler handler = this.j;
        handler.getClass();
        li0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = mr2Var;
        ((CopyOnWriteArrayList) li0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = li0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = mr2Var;
        copyOnWriteArrayList.add(obj2);
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        fb3 fb3Var = this.h;
        fb3Var.getClass();
        li0Var.l(r1, sl8Var, fb3Var);
        if (this.b.isEmpty()) {
            li0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
