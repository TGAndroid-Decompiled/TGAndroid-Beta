package defpackage;
public enum bre extends vre {
    public bre() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        if (xl1Var.o()) {
            woeVar.e.append(xl1Var.e());
            return;
        }
        char d = xl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                qpe qpeVar = vre.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            woeVar.e.append(d);
                            return;
                        }
                    } else {
                        fpeVar.l(this);
                        fpeVar.j();
                        fpeVar.c = qpeVar;
                        return;
                    }
                } else {
                    fpeVar.j();
                    fpeVar.c = qpeVar;
                    return;
                }
            }
            fpeVar.c = vre.u0;
            return;
        }
        fpeVar.m(this);
        woeVar.e.append((char) 65533);
    }
}
