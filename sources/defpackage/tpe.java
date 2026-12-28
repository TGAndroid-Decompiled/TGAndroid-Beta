package defpackage;
public enum tpe extends vre {
    public tpe() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.j()) {
            fpeVar.l(this);
            fpeVar.c = vre.a;
            return;
        }
        char i = xl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    fpeVar.h(xl1Var.g('-', '<', 0));
                    return;
                } else {
                    fpeVar.a(vre.R);
                    return;
                }
            }
            fpeVar.f('-');
            fpeVar.a(vre.P);
            return;
        }
        fpeVar.m(this);
        xl1Var.a();
        fpeVar.f((char) 65533);
    }
}
