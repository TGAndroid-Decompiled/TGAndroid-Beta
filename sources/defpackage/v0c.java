package defpackage;
public enum v0c extends v1c {
    public v0c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = vybVar.e;
                    sb.append('-');
                    sb.append(d);
                    fzbVar.c = u0cVar;
                    return;
                }
                fzbVar.l(this);
                fzbVar.i();
                fzbVar.c = v1c.a;
                return;
            }
            fzbVar.c = v1c.m0;
            return;
        }
        fzbVar.m(this);
        StringBuilder sb2 = vybVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        fzbVar.c = u0cVar;
    }
}
