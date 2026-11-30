package defpackage;
public enum jzb extends p0c {
    public jzb() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        kyb kybVar = p0c.a;
        if (d != '>') {
            if (d != 65535) {
                zxbVar.m(this);
                kk1Var.q();
                zxbVar.c = p0c.X;
                return;
            }
            zxbVar.l(this);
            zxbVar.c = kybVar;
            return;
        }
        zxbVar.i.l = true;
        zxbVar.k();
        zxbVar.c = kybVar;
    }
}
