package defpackage;
public final class vca implements g21 {
    public final h31 a;
    public final xca b;

    public vca(xca xcaVar, h31 h31Var) {
        this.b = xcaVar;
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
