package defpackage;
public enum pyb extends p0c {
    public pyb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
            return;
        }
        char d = kk1Var.d();
        nyb nybVar = p0c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        zxbVar.f(d);
                        zxbVar.c = nybVar;
                        return;
                    }
                    zxbVar.f(d);
                    zxbVar.c = p0c.f;
                    return;
                }
                zxbVar.c = p0c.O;
                return;
            }
            zxbVar.f(d);
            return;
        }
        zxbVar.m(this);
        zxbVar.f((char) 65533);
        zxbVar.c = nybVar;
    }
}
