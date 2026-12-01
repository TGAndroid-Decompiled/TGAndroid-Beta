package defpackage;
public enum b1c extends x1c {
    public b1c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c1c c1cVar = x1c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    hzbVar.m(this);
                    hzbVar.c = c1cVar;
                    return;
                }
                hzbVar.l(this);
            }
            hzbVar.m(this);
            hzbVar.m.s();
            hzbVar.j();
            hzbVar.c = x1c.a;
            return;
        }
        hzbVar.c = c1cVar;
    }
}
