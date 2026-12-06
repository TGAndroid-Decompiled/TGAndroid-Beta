package defpackage;
public enum e2c extends m4c {
    public e2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        if (d != '!') {
            if (d != '/') {
                w1cVar.h("<");
                pl1Var.q();
                w1cVar.c = m4c.f;
                return;
            }
            w1cVar.e();
            w1cVar.c = m4c.H;
            return;
        }
        w1cVar.h("<!");
        w1cVar.c = m4c.J;
    }
}
