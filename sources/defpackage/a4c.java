package defpackage;
public enum a4c extends g5c {
    public a4c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        b3c b3cVar = g5c.a;
        if (d != '>') {
            if (d != 65535) {
                q2cVar.m(this);
                ul1Var.q();
                q2cVar.c = g5c.X;
                return;
            }
            q2cVar.l(this);
            q2cVar.c = b3cVar;
            return;
        }
        q2cVar.i.l = true;
        q2cVar.k();
        q2cVar.c = b3cVar;
    }
}
