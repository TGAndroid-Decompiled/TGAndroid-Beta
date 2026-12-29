package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class ei0 implements m55 {
    public final yke a;
    public k55 b = new d8i((byte) 14);
    public l55 c = new jbi((byte) 14);
    public j55 d = new jz((byte) 12);
    public Executor e = cs3.a;
    public int f = -1;
    public int g = -1;

    public ei0(int i, boolean z) {
        this.a = new yke(i, z);
    }

    public pwa a(int i, int i2) {
        return new pwa(i, i2);
    }

    @Override
    public final void b() {
        this.c.s();
    }

    @Override
    public void c(g55 g55Var, n55 n55Var, long j) {
        try {
            int i = this.f;
            int i2 = n55Var.c;
            int i3 = n55Var.d;
            yke ykeVar = this.a;
            if (i != i2 || this.g != i3 || !((s16) ykeVar.e()).hasNext()) {
                int i4 = n55Var.c;
                this.f = i4;
                this.g = i3;
                pwa a = a(i4, i3);
                ykeVar.c(g55Var, a.a, a.b);
            }
            n55 f = ykeVar.f();
            agg.n(f.b, f.c, f.d);
            if (i()) {
                agg.f();
            }
            h(n55Var.a, j);
            this.b.I(n55Var);
            this.c.l1(f, j);
        } catch (hef | p55 e) {
            this.e.execute(new j20(this, e, (byte) 8));
        }
    }

    @Override
    public void d(n55 n55Var) {
        yke ykeVar = this.a;
        ArrayDeque arrayDeque = ykeVar.b;
        if (!arrayDeque.contains(n55Var)) {
            return;
        }
        wyh.q(arrayDeque.contains(n55Var));
        arrayDeque.remove(n55Var);
        ykeVar.a.add(n55Var);
        this.b.C();
    }

    @Override
    public final void e(Executor executor, pg3 pg3Var) {
        this.e = executor;
        this.d = pg3Var;
    }

    @Override
    public final void f(d57 d57Var) {
        this.c = d57Var;
    }

    @Override
    public void flush() {
        yke ykeVar = this.a;
        ArrayDeque arrayDeque = ykeVar.a;
        ArrayDeque arrayDeque2 = ykeVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.F0();
        for (int i = 0; i < ykeVar.c; i++) {
            this.b.C();
        }
    }

    @Override
    public final void g(k55 k55Var) {
        this.b = k55Var;
        for (int i = 0; i < this.a.d(); i++) {
            k55Var.C();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
