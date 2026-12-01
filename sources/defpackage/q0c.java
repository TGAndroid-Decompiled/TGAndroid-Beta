package defpackage;
public enum q0c extends s1c {
    public q0c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        syb sybVar = czbVar.n;
        char d = wk1Var.d();
        r0c r0cVar = s1c.k0;
        if (d != 0) {
            if (d != '-') {
                nzb nzbVar = s1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        sybVar.e.append(d);
                        czbVar.c = r0cVar;
                        return;
                    }
                    czbVar.l(this);
                    czbVar.i();
                    czbVar.c = nzbVar;
                    return;
                }
                czbVar.m(this);
                czbVar.i();
                czbVar.c = nzbVar;
                return;
            }
            czbVar.c = s1c.j0;
            return;
        }
        czbVar.m(this);
        sybVar.e.append((char) 65533);
        czbVar.c = r0cVar;
    }
}
