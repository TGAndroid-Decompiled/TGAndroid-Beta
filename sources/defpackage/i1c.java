package defpackage;
public enum i1c extends x1c {
    public i1c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\'') {
                szb szbVar = x1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        yybVar.f.append(d);
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.j();
                    hzbVar.c = szbVar;
                    return;
                }
                hzbVar.m(this);
                hzbVar.j();
                hzbVar.c = szbVar;
                return;
            }
            hzbVar.c = x1c.w0;
            return;
        }
        hzbVar.m(this);
        yybVar.f.append((char) 65533);
    }
}
