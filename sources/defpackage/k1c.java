package defpackage;
public enum k1c extends s1c {
    public k1c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        tyb tybVar = czbVar.m;
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\'') {
                nzb nzbVar = s1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        tybVar.g.append(d);
                        return;
                    }
                    czbVar.l(this);
                    czbVar.j();
                    czbVar.c = nzbVar;
                    return;
                }
                czbVar.m(this);
                czbVar.j();
                czbVar.c = nzbVar;
                return;
            }
            czbVar.c = s1c.C0;
            return;
        }
        czbVar.m(this);
        tybVar.g.append((char) 65533);
    }
}
