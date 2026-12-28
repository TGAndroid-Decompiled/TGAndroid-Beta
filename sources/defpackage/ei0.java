package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class ei0 implements l55 {
    public final aie a;
    public j55 b = new k4i((byte) 14);
    public k55 c = new q7i((byte) 14);
    public i55 d = new jz((byte) 12);
    public Executor e = bs3.a;
    public int f = -1;
    public int g = -1;

    public ei0(int i, boolean z) {
        this.a = new aie(i, z);
    }

    public vua a(int i, int i2) {
        return new vua(i, i2);
    }

    @Override
    public final void b() {
        this.c.s();
    }

    @Override
    public void c(f55 f55Var, m55 m55Var, long j) {
        try {
            int i = this.f;
            int i2 = m55Var.c;
            int i3 = m55Var.d;
            aie aieVar = this.a;
            if (i != i2 || this.g != i3 || !((r16) aieVar.e()).hasNext()) {
                int i4 = m55Var.c;
                this.f = i4;
                this.g = i3;
                vua a = a(i4, i3);
                aieVar.c(f55Var, a.a, a.b);
            }
            m55 f = aieVar.f();
            ncg.n(f.b, f.c, f.d);
            if (i()) {
                ncg.f();
            }
            h(m55Var.a, j);
            this.b.I(m55Var);
            this.c.i1(f, j);
        } catch (laf | o55 e) {
            this.e.execute(new j20(this, e, (byte) 8));
        }
    }

    @Override
    public void d(m55 m55Var) {
        aie aieVar = this.a;
        ArrayDeque arrayDeque = aieVar.b;
        if (!arrayDeque.contains(m55Var)) {
            return;
        }
        evh.q(arrayDeque.contains(m55Var));
        arrayDeque.remove(m55Var);
        aieVar.a.add(m55Var);
        this.b.C();
    }

    @Override
    public final void e(Executor executor, og3 og3Var) {
        this.e = executor;
        this.d = og3Var;
    }

    @Override
    public final void f(w37 w37Var) {
        this.c = w37Var;
    }

    @Override
    public void flush() {
        aie aieVar = this.a;
        ArrayDeque arrayDeque = aieVar.a;
        ArrayDeque arrayDeque2 = aieVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.E0();
        for (int i = 0; i < aieVar.c; i++) {
            this.b.C();
        }
    }

    @Override
    public final void g(j55 j55Var) {
        this.b = j55Var;
        for (int i = 0; i < this.a.d(); i++) {
            j55Var.C();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
