package defpackage;
public enum nre extends vre {
    public nre() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        char d = xl1Var.d();
        if (d != 0) {
            if (d != '\'') {
                qpe qpeVar = vre.a;
                if (d != '>') {
                    if (d != 65535) {
                        woeVar.g.append(d);
                        return;
                    }
                    fpeVar.l(this);
                    fpeVar.j();
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.m(this);
                fpeVar.j();
                fpeVar.c = qpeVar;
                return;
            }
            fpeVar.c = vre.F0;
            return;
        }
        fpeVar.m(this);
        woeVar.g.append((char) 65533);
    }
}
