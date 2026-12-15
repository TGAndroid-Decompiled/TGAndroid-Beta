package defpackage;
public enum q4c extends t6c {
    public q4c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.m('-')) {
            d4cVar.f('-');
            d4cVar.a(t6c.N);
            return;
        }
        d4cVar.c = t6c.f;
    }
}
