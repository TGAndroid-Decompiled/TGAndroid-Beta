package defpackage;
public enum d3c extends g5c {
    public d3c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.m('-')) {
            q2cVar.f('-');
            q2cVar.a(g5c.N);
            return;
        }
        q2cVar.c = g5c.f;
    }
}
