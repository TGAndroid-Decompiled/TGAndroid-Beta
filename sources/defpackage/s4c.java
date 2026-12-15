package defpackage;
public enum s4c extends a7c {
    public s4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '!') {
            if (d != '/') {
                k4cVar.h("<");
                ul1Var.q();
                k4cVar.c = a7c.f;
                return;
            }
            k4cVar.e();
            k4cVar.c = a7c.H;
            return;
        }
        k4cVar.h("<!");
        k4cVar.c = a7c.J;
    }
}
