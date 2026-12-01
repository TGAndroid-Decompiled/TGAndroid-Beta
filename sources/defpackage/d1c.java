package defpackage;
public enum d1c extends s1c {
    public d1c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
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
                        tybVar.f.append(d);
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
            czbVar.c = s1c.w0;
            return;
        }
        czbVar.m(this);
        tybVar.f.append((char) 65533);
    }
}
