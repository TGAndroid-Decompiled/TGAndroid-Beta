package defpackage;
public enum dqe extends vre {
    public dqe() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        aqe aqeVar = vre.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            fpeVar.f(d);
                            fpeVar.c = aqeVar;
                            return;
                        }
                        fpeVar.l(this);
                        fpeVar.c = vre.a;
                        return;
                    }
                    fpeVar.f(d);
                    fpeVar.c = vre.f;
                    return;
                }
                fpeVar.f(d);
                fpeVar.c = vre.Y;
                return;
            }
            fpeVar.f(d);
            return;
        }
        fpeVar.m(this);
        fpeVar.f((char) 65533);
        fpeVar.c = aqeVar;
    }
}
