package defpackage;
public enum are extends vre {
    public are() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        boolean o = xl1Var.o();
        bre breVar = vre.t0;
        if (o) {
            woeVar.s();
            fpeVar.c = breVar;
            return;
        }
        char d = xl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        woeVar.s();
                        woeVar.e.append(d);
                        fpeVar.c = breVar;
                        return;
                    }
                    return;
                }
                fpeVar.l(this);
                woeVar.s();
                fpeVar.j();
                fpeVar.c = vre.a;
                return;
            }
            return;
        }
        fpeVar.m(this);
        woeVar.s();
        woeVar.e.append((char) 65533);
        fpeVar.c = breVar;
    }
}
