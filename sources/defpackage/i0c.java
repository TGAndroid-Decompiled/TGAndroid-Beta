package defpackage;
public enum i0c extends q2c {
    public i0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        if (d != '!') {
            if (d != '/') {
                a0cVar.h("<");
                kl1Var.q();
                a0cVar.c = q2c.f;
                return;
            }
            a0cVar.e();
            a0cVar.c = q2c.H;
            return;
        }
        a0cVar.h("<!");
        a0cVar.c = q2c.J;
    }
}
