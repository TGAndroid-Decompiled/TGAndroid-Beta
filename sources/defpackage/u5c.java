package defpackage;
public enum u5c extends a7c {
    public u5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        v4c v4cVar = a7c.a;
        if (d != '>') {
            if (d != 65535) {
                k4cVar.m(this);
                ul1Var.q();
                k4cVar.c = a7c.X;
                return;
            }
            k4cVar.l(this);
            k4cVar.c = v4cVar;
            return;
        }
        k4cVar.i.l = true;
        k4cVar.k();
        k4cVar.c = v4cVar;
    }
}
