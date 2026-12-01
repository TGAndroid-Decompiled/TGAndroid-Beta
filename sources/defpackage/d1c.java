package defpackage;
public enum d1c extends x1c {
    public d1c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        if (wk1Var.o()) {
            yybVar.e.append(wk1Var.e());
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                szb szbVar = x1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            yybVar.e.append(d);
                            return;
                        }
                    } else {
                        hzbVar.l(this);
                        hzbVar.j();
                        hzbVar.c = szbVar;
                        return;
                    }
                } else {
                    hzbVar.j();
                    hzbVar.c = szbVar;
                    return;
                }
            }
            hzbVar.c = x1c.r0;
            return;
        }
        hzbVar.m(this);
        yybVar.e.append((char) 65533);
    }
}
