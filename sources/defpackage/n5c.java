package defpackage;
public enum n5c extends t6c {
    public n5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o4c o4cVar = t6c.a;
        if (d != '>') {
            if (d != 65535) {
                d4cVar.m(this);
                ul1Var.q();
                d4cVar.c = t6c.X;
                return;
            }
            d4cVar.l(this);
            d4cVar.c = o4cVar;
            return;
        }
        d4cVar.i.l = true;
        d4cVar.k();
        d4cVar.c = o4cVar;
    }
}
