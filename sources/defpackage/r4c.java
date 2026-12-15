package defpackage;
public enum r4c extends c7c {
    public r4c() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            m4cVar.e();
            m4cVar.a(c7c.E);
            return;
        }
        m4cVar.f('<');
        m4cVar.c = c7c.e;
    }
}
