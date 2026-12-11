package defpackage;
public enum s2c extends a5c {
    public s2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d != '!') {
            if (d != '/') {
                k2cVar.h("<");
                rl1Var.q();
                k2cVar.c = a5c.f;
                return;
            }
            k2cVar.e();
            k2cVar.c = a5c.H;
            return;
        }
        k2cVar.h("<!");
        k2cVar.c = a5c.J;
    }
}
