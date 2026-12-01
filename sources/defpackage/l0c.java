package defpackage;
public enum l0c extends s1c {
    public l0c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        d0c d0cVar = s1c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                nzb nzbVar = s1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        czbVar.m(this);
                        wk1Var.q();
                        czbVar.c = d0cVar;
                        return;
                    }
                    czbVar.l(this);
                    czbVar.c = nzbVar;
                    return;
                }
                czbVar.k();
                czbVar.c = nzbVar;
                return;
            }
            czbVar.c = s1c.f0;
            return;
        }
        czbVar.c = d0cVar;
    }
}
