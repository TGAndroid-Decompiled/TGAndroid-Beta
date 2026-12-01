package defpackage;
public enum q0c extends x1c {
    public q0c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        i0c i0cVar = x1c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                szb szbVar = x1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        hzbVar.m(this);
                        wk1Var.q();
                        hzbVar.c = i0cVar;
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.c = szbVar;
                    return;
                }
                hzbVar.k();
                hzbVar.c = szbVar;
                return;
            }
            hzbVar.c = x1c.f0;
            return;
        }
        hzbVar.c = i0cVar;
    }
}
