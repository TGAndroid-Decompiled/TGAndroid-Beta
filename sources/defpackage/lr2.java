package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class lr2 extends rg0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (kr2 kr2Var : this.i.values()) {
            kr2Var.a.d(kr2Var.b);
        }
    }

    @Override
    public final void g() {
        for (kr2 kr2Var : this.i.values()) {
            kr2Var.a.f(kr2Var.b);
        }
    }

    @Override
    public void k() {
        for (kr2 kr2Var : this.i.values()) {
            kr2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (kr2 kr2Var : hashMap.values()) {
            rg0 rg0Var = kr2Var.a;
            jr2 jr2Var = kr2Var.c;
            rg0Var.p(kr2Var.b);
            rg0Var.s(jr2Var);
            rg0Var.r(jr2Var);
        }
        hashMap.clear();
    }

    public abstract z07 u(Integer num, z07 z07Var);

    public abstract void x(Integer num, rg0 rg0Var, qub qubVar);

    public final void y(final Integer num, rg0 rg0Var) {
        HashMap hashMap = this.i;
        yye.f(!hashMap.containsKey(num));
        ?? r1 = new a17() {
            @Override
            public final void a(rg0 rg0Var2, qub qubVar) {
                lr2.this.x(num, rg0Var2, qubVar);
            }
        };
        jr2 jr2Var = new jr2(this, num);
        hashMap.put(num, new kr2(rg0Var, r1, jr2Var));
        Handler handler = this.j;
        handler.getClass();
        rg0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = jr2Var;
        ((CopyOnWriteArrayList) rg0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = rg0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = jr2Var;
        copyOnWriteArrayList.add(obj2);
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        ua3 ua3Var = this.h;
        ua3Var.getClass();
        rg0Var.l(r1, ki8Var, ua3Var);
        if (this.b.isEmpty()) {
            rg0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
