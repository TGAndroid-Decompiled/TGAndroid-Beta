package defpackage;
public enum v0c extends s1c {
    public v0c() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = sybVar.e;
                        sb.append("--!");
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
            sybVar.e.append("--!");
            czbVar.c = s1c.l0;
            return;
        }
        czbVar.m(this);
        StringBuilder sb2 = sybVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        czbVar.c = r0cVar;
    }
}
