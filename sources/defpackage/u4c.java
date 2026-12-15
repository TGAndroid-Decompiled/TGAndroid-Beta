package defpackage;
public enum u4c extends t6c {
    public u4c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            d4cVar.e();
            d4cVar.h.append(ul1Var.i());
            d4cVar.h("<" + ul1Var.i());
            d4cVar.a(t6c.R);
        } else if (ul1Var.m('/')) {
            d4cVar.e();
            d4cVar.a(t6c.P);
        } else {
            d4cVar.f('<');
            d4cVar.c = t6c.L;
        }
    }
}
