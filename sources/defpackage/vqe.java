package defpackage;
public enum vqe extends vre {
    public vqe() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = voeVar.e;
                    sb.append('-');
                    sb.append(d);
                    fpeVar.c = uqeVar;
                    return;
                }
                fpeVar.l(this);
                fpeVar.i();
                fpeVar.c = vre.a;
                return;
            }
            fpeVar.c = vre.p0;
            return;
        }
        fpeVar.m(this);
        StringBuilder sb2 = voeVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        fpeVar.c = uqeVar;
    }
}
