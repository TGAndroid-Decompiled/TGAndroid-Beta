package defpackage;
public enum j2c extends m4c {
    public j2c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.m('-')) {
            w1cVar.f('-');
            w1cVar.a(m4c.N);
            return;
        }
        w1cVar.c = m4c.f;
    }
}
