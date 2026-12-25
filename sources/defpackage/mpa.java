package defpackage;
public final class mpa implements t41 {
    public final u51 a;
    public final opa b;

    public mpa(opa opaVar, u51 u51Var) {
        this.b = opaVar;
        this.a = u51Var;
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
    public final void d(u51 u51Var) {
    }
}
