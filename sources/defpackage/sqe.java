package defpackage;
public enum sqe extends vre {
    public sqe() {
        super("CommentStart", 44);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d != 0) {
            if (d != '-') {
                qpe qpeVar = vre.a;
                if (d != '>') {
                    if (d != 65535) {
                        voeVar.e.append(d);
                        fpeVar.c = uqeVar;
                        return;
                    }
                    fpeVar.l(this);
                    fpeVar.i();
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.m(this);
                fpeVar.i();
                fpeVar.c = qpeVar;
                return;
            }
            fpeVar.c = vre.m0;
            return;
        }
        fpeVar.m(this);
        voeVar.e.append((char) 65533);
        fpeVar.c = uqeVar;
    }
}
