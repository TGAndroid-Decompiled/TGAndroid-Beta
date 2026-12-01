package defpackage;
public enum c1c extends x1c {
    public c1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        boolean o = wk1Var.o();
        d1c d1cVar = x1c.q0;
        if (o) {
            yybVar.s();
            hzbVar.c = d1cVar;
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        yybVar.s();
                        yybVar.e.append(d);
                        hzbVar.c = d1cVar;
                        return;
                    }
                    return;
                }
                hzbVar.l(this);
                yybVar.s();
                hzbVar.j();
                hzbVar.c = x1c.a;
                return;
            }
            return;
        }
        hzbVar.m(this);
        yybVar.s();
        yybVar.e.append((char) 65533);
        hzbVar.c = d1cVar;
    }
}
