package defpackage;
public enum d5c extends c7c {
    public d5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            m4cVar.e();
            m4cVar.h.append(ul1Var.i());
            m4cVar.h("<" + ul1Var.i());
            m4cVar.a(c7c.R);
        } else if (ul1Var.m('/')) {
            m4cVar.e();
            m4cVar.a(c7c.P);
        } else {
            m4cVar.f('<');
            m4cVar.c = c7c.L;
        }
    }
}
