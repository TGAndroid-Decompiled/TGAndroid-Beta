package defpackage;
public enum p1c extends x1c {
    public p1c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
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
                        yybVar.g.append(d);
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
            hzbVar.c = x1c.C0;
            return;
        }
        hzbVar.m(this);
        yybVar.g.append((char) 65533);
    }
}
