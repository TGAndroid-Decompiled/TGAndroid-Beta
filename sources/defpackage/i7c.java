package defpackage;
public enum i7c extends t9c {
    public i7c() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.m('/')) {
            d7cVar.e();
            d7cVar.a(t9c.E);
            return;
        }
        d7cVar.f('<');
        d7cVar.c = t9c.e;
    }
}
