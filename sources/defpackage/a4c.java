package defpackage;
public enum a4c extends a5c {
    public a4c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        a2c a2cVar = k2cVar.n;
        char d = rl1Var.d();
        z3c z3cVar = a5c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = a2cVar.e;
                    sb.append('-');
                    sb.append(d);
                    k2cVar.c = z3cVar;
                    return;
                }
                k2cVar.l(this);
                k2cVar.i();
                k2cVar.c = a5c.a;
                return;
            }
            k2cVar.c = a5c.m0;
            return;
        }
        k2cVar.m(this);
        StringBuilder sb2 = a2cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        k2cVar.c = z3cVar;
    }
}
