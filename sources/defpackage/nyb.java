package defpackage;
public enum nyb extends p0c {
    public nyb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            zxbVar.l(this);
            zxbVar.c = p0c.a;
            return;
        }
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    zxbVar.h(kk1Var.g('-', '<', 0));
                    return;
                } else {
                    zxbVar.a(p0c.O);
                    return;
                }
            }
            zxbVar.f('-');
            zxbVar.a(p0c.M);
            return;
        }
        zxbVar.m(this);
        kk1Var.a();
        zxbVar.f((char) 65533);
    }
}
