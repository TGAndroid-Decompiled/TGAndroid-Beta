package defpackage;
public enum a5c extends g5c {
    public a5c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        b3c b3cVar = g5c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            q2cVar.j();
            q2cVar.c = b3cVar;
            return;
        }
        q2cVar.j();
        q2cVar.c = b3cVar;
    }
}
