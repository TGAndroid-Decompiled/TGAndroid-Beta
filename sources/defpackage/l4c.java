package defpackage;
public enum l4c extends t6c {
    public l4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '!') {
            if (d != '/') {
                d4cVar.h("<");
                ul1Var.q();
                d4cVar.c = t6c.f;
                return;
            }
            d4cVar.e();
            d4cVar.c = t6c.H;
            return;
        }
        d4cVar.h("<!");
        d4cVar.c = t6c.J;
    }
}
