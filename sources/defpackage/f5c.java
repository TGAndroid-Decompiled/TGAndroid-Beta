package defpackage;
public enum f5c extends e7c {
    public f5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.e();
            o4cVar.h.append(ul1Var.i());
            o4cVar.h("<" + ul1Var.i());
            o4cVar.a(e7c.R);
        } else if (ul1Var.m('/')) {
            o4cVar.e();
            o4cVar.a(e7c.P);
        } else {
            o4cVar.f('<');
            o4cVar.c = e7c.L;
        }
    }
}
