package defpackage;
public enum t0c extends s1c {
    public t0c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        syb sybVar = czbVar.n;
        char d = wk1Var.d();
        r0c r0cVar = s1c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    nzb nzbVar = s1c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            czbVar.m(this);
                            StringBuilder sb = sybVar.e;
                            sb.append("--");
                            sb.append(d);
                            czbVar.c = r0cVar;
                            return;
                        }
                        czbVar.l(this);
                        czbVar.i();
                        czbVar.c = nzbVar;
                        return;
                    }
                    czbVar.i();
                    czbVar.c = nzbVar;
                    return;
                }
                czbVar.m(this);
                sybVar.e.append('-');
                return;
            }
            czbVar.m(this);
            czbVar.c = s1c.n0;
            return;
        }
        czbVar.m(this);
        StringBuilder sb2 = sybVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        czbVar.c = r0cVar;
    }
}
