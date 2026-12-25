package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class aj0 implements r95 {
    public final d6c a;
    public p95 b = new ntf((byte) 14);
    public q95 c = new twf((byte) 14);
    public o95 d = new a00((byte) 12);
    public Executor e = gv3.a;
    public int f = -1;
    public int g = -1;

    public aj0(int i, boolean z) {
        this.a = new d6c(i, z);
    }

    public e5b a(int i, int i2) {
        return new e5b(i, i2);
    }

    @Override
    public final void b() {
        this.c.m();
    }

    @Override
    public void c(l95 l95Var, s95 s95Var, long j) {
        try {
            int i = this.f;
            int i2 = s95Var.c;
            int i3 = s95Var.d;
            d6c d6cVar = this.a;
            if (i != i2 || this.g != i3 || !((o76) d6cVar.e()).hasNext()) {
                int i4 = s95Var.c;
                this.f = i4;
                this.g = i3;
                e5b a = a(i4, i3);
                d6cVar.c(l95Var, a.a, a.b);
            }
            s95 f = d6cVar.f();
            i1e.n(f.b, f.c, f.d);
            if (i()) {
                i1e.f();
            }
            h(s95Var.a, j);
            this.b.Y(s95Var);
            this.c.G0(f, j);
        } catch (jzc | u95 e) {
            this.e.execute(new a30(this, e, (byte) 8));
        }
    }

    @Override
    public void d(s95 s95Var) {
        d6c d6cVar = this.a;
        ArrayDeque arrayDeque = d6cVar.b;
        if (!arrayDeque.contains(s95Var)) {
            return;
        }
        tjf.q(arrayDeque.contains(s95Var));
        arrayDeque.remove(s95Var);
        d6cVar.a.add(s95Var);
        this.b.J();
    }

    @Override
    public final void e(Executor executor, qj3 qj3Var) {
        this.e = executor;
        this.d = qj3Var;
    }

    @Override
    public final void f(ma7 ma7Var) {
        this.c = ma7Var;
    }

    @Override
    public void flush() {
        d6c d6cVar = this.a;
        ArrayDeque arrayDeque = d6cVar.a;
        ArrayDeque arrayDeque2 = d6cVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.T0();
        for (int i = 0; i < d6cVar.c; i++) {
            this.b.J();
        }
    }

    @Override
    public final void g(p95 p95Var) {
        this.b = p95Var;
        for (int i = 0; i < this.a.d(); i++) {
            p95Var.J();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
