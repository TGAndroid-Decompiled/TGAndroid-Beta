package defpackage;
public enum o0c extends v1c {
    public o0c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        g0c g0cVar = v1c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                qzb qzbVar = v1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        fzbVar.m(this);
                        wk1Var.q();
                        fzbVar.c = g0cVar;
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.c = qzbVar;
                    return;
                }
                fzbVar.k();
                fzbVar.c = qzbVar;
                return;
            }
            fzbVar.c = v1c.f0;
            return;
        }
        fzbVar.c = g0cVar;
    }
}
