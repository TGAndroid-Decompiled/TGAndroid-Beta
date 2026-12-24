package defpackage;
public enum l7c extends t9c {
    public l7c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d != '!') {
            if (d != '/') {
                d7cVar.h("<");
                rl1Var.q();
                d7cVar.c = t9c.f;
                return;
            }
            d7cVar.e();
            d7cVar.c = t9c.H;
            return;
        }
        d7cVar.h("<!");
        d7cVar.c = t9c.J;
    }
}
