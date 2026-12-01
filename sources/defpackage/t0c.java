package defpackage;
public enum t0c extends v1c {
    public t0c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d != 0) {
            if (d != '-') {
                qzb qzbVar = v1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        vybVar.e.append(d);
                        fzbVar.c = u0cVar;
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.i();
                    fzbVar.c = qzbVar;
                    return;
                }
                fzbVar.m(this);
                fzbVar.i();
                fzbVar.c = qzbVar;
                return;
            }
            fzbVar.c = v1c.j0;
            return;
        }
        fzbVar.m(this);
        vybVar.e.append((char) 65533);
        fzbVar.c = u0cVar;
    }
}
