package defpackage;
public enum i4c extends t6c {
    public i4c() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            d4cVar.e();
            d4cVar.a(t6c.E);
            return;
        }
        d4cVar.f('<');
        d4cVar.c = t6c.e;
    }
}
