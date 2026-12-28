package defpackage;
public enum fre extends vre {
    public fre() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        char d = xl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                qpe qpeVar = vre.a;
                if (d != '>') {
                    if (d != 65535) {
                        woeVar.f.append(d);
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
            fpeVar.c = vre.z0;
            return;
        }
        fpeVar.m(this);
        woeVar.f.append((char) 65533);
    }
}
