package defpackage;
public enum aqe extends vre {
    public aqe() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char i = xl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        fpeVar.h(xl1Var.g('-', '<', 0));
                        return;
                    }
                    fpeVar.l(this);
                    fpeVar.c = vre.a;
                    return;
                }
                fpeVar.f(i);
                fpeVar.a(vre.Y);
                return;
            }
            fpeVar.f(i);
            fpeVar.a(vre.W);
            return;
        }
        fpeVar.m(this);
        xl1Var.a();
        fpeVar.f((char) 65533);
    }
}
