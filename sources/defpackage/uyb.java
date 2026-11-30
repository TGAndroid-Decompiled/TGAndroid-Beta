package defpackage;
public enum uyb extends p0c {
    public uyb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        zxbVar.h(kk1Var.g('-', '<', 0));
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.c = p0c.a;
                    return;
                }
                zxbVar.f(i);
                zxbVar.a(p0c.V);
                return;
            }
            zxbVar.f(i);
            zxbVar.a(p0c.T);
            return;
        }
        zxbVar.m(this);
        kk1Var.a();
        zxbVar.f((char) 65533);
    }
}
