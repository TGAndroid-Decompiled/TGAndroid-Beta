package defpackage;
public final class qfa implements d31 {
    public final e41 a;
    public final sfa b;

    public qfa(sfa sfaVar, e41 e41Var) {
        this.b = sfaVar;
        this.a = e41Var;
    }

    @Override
    public final void a() {
        this.b.H.add(this.a);
    }

    @Override
    public final void b() {
        this.b.H.remove(this.a);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(e41 e41Var) {
    }
}
