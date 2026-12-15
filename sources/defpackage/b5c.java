package defpackage;
public enum b5c extends a7c {
    public b5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.e();
            k4cVar.h.append(ul1Var.i());
            k4cVar.h("<" + ul1Var.i());
            k4cVar.a(a7c.R);
        } else if (ul1Var.m('/')) {
            k4cVar.e();
            k4cVar.a(a7c.P);
        } else {
            k4cVar.f('<');
            k4cVar.c = a7c.L;
        }
    }
}
