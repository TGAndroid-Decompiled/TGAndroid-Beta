package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class aj0 implements t95 {
    public final k7c a;
    public r95 b = new wuf((byte) 14);
    public s95 c = new cyf((byte) 14);
    public q95 d = new a00((byte) 12);
    public Executor e = iv3.a;
    public int f = -1;
    public int g = -1;

    public aj0(int i, boolean z) {
        this.a = new k7c(i, z);
    }

    public d6b a(int i, int i2) {
        return new d6b(i, i2);
    }

    @Override
    public final void b() {
        this.c.m();
    }

    @Override
    public void c(n95 n95Var, u95 u95Var, long j) {
        try {
            int i = this.f;
            int i2 = u95Var.c;
            int i3 = u95Var.d;
            k7c k7cVar = this.a;
            if (i != i2 || this.g != i3 || !((r76) k7cVar.e()).hasNext()) {
                int i4 = u95Var.c;
                this.f = i4;
                this.g = i3;
                d6b a = a(i4, i3);
                k7cVar.c(n95Var, a.a, a.b);
            }
            u95 f = k7cVar.f();
            q2e.n(f.b, f.c, f.d);
            if (i()) {
                q2e.f();
            }
            h(u95Var.a, j);
            this.b.Z(u95Var);
            this.c.H0(f, j);
        } catch (v0d | w95 e) {
            this.e.execute(new a30(this, e, (byte) 8));
        }
    }

    @Override
    public void d(u95 u95Var) {
        k7c k7cVar = this.a;
        ArrayDeque arrayDeque = k7cVar.b;
        if (!arrayDeque.contains(u95Var)) {
            return;
        }
        alf.q(arrayDeque.contains(u95Var));
        arrayDeque.remove(u95Var);
        k7cVar.a.add(u95Var);
        this.b.J();
    }

    @Override
    public final void e(Executor executor, sj3 sj3Var) {
        this.e = executor;
        this.d = sj3Var;
    }

    @Override
    public final void f(bb7 bb7Var) {
        this.c = bb7Var;
    }

    @Override
    public void flush() {
        k7c k7cVar = this.a;
        ArrayDeque arrayDeque = k7cVar.a;
        ArrayDeque arrayDeque2 = k7cVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.U0();
        for (int i = 0; i < k7cVar.c; i++) {
            this.b.J();
        }
    }

    @Override
    public final void g(r95 r95Var) {
        this.b = r95Var;
        for (int i = 0; i < this.a.d(); i++) {
            r95Var.J();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
