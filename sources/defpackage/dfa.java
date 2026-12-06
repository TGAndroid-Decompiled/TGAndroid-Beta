package defpackage;
public final class dfa implements y21 {
    public final z31 a;
    public final ffa b;

    public dfa(ffa ffaVar, z31 z31Var) {
        this.b = ffaVar;
        this.a = z31Var;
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
    public final void d(z31 z31Var) {
    }
}
