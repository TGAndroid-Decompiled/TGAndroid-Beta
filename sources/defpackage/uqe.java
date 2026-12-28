package defpackage;
public enum uqe extends vre {
    public uqe() {
        super("Comment", 46);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char i = xl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    voeVar.e.append(xl1Var.g('-', 0));
                    return;
                }
                fpeVar.l(this);
                fpeVar.i();
                fpeVar.c = vre.a;
                return;
            }
            fpeVar.a(vre.o0);
            return;
        }
        fpeVar.m(this);
        xl1Var.a();
        voeVar.e.append((char) 65533);
    }
}
