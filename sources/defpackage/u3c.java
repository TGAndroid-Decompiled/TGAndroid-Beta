package defpackage;
public enum u3c extends a5c {
    public u3c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        v2c v2cVar = a5c.a;
        if (d != '>') {
            if (d != 65535) {
                k2cVar.m(this);
                rl1Var.q();
                k2cVar.c = a5c.X;
                return;
            }
            k2cVar.l(this);
            k2cVar.c = v2cVar;
            return;
        }
        k2cVar.i.l = true;
        k2cVar.k();
        k2cVar.c = v2cVar;
    }
}
