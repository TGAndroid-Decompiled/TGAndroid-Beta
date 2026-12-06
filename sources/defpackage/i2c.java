package defpackage;
public enum i2c extends m4c {
    public i2c() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.m('-')) {
            w1cVar.f('-');
            w1cVar.a(m4c.K);
            return;
        }
        w1cVar.c = m4c.f;
    }
}
