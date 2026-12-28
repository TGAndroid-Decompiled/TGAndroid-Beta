package defpackage;
public enum upe extends vre {
    public upe() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.j()) {
            fpeVar.l(this);
            fpeVar.c = vre.a;
            return;
        }
        char d = xl1Var.d();
        tpe tpeVar = vre.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    fpeVar.f(d);
                    fpeVar.c = tpeVar;
                    return;
                }
                fpeVar.c = vre.R;
                return;
            }
            fpeVar.f(d);
            fpeVar.c = vre.Q;
            return;
        }
        fpeVar.m(this);
        fpeVar.f((char) 65533);
        fpeVar.c = tpeVar;
    }
}
