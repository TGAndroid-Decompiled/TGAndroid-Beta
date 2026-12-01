package defpackage;
public final class sca implements g21 {
    public final h31 a;
    public final uca b;

    public sca(uca ucaVar, h31 h31Var) {
        this.b = ucaVar;
        this.a = h31Var;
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
    public final void d(h31 h31Var) {
    }
}
