package defpackage;
public enum b2c extends m4c {
    public b2c() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.m('/')) {
            w1cVar.e();
            w1cVar.a(m4c.E);
            return;
        }
        w1cVar.f('<');
        w1cVar.c = m4c.e;
    }
}
