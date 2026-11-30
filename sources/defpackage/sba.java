package defpackage;
public final class sba implements v11 {
    public final w21 a;
    public final uba b;

    public sba(uba ubaVar, w21 w21Var) {
        this.b = ubaVar;
        this.a = w21Var;
    }

    @Override
    public final void a() {
        this.b.G.add(this.a);
    }

    @Override
    public final void b() {
        this.b.G.remove(this.a);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(w21 w21Var) {
    }
}
