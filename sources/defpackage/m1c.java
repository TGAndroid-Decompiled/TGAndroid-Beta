package defpackage;
public enum m1c extends v1c {
    public m1c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                qzb qzbVar = v1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        wybVar.g.append(d);
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.j();
                    fzbVar.c = qzbVar;
                    return;
                }
                fzbVar.m(this);
                fzbVar.j();
                fzbVar.c = qzbVar;
                return;
            }
            fzbVar.c = v1c.C0;
            return;
        }
        fzbVar.m(this);
        wybVar.g.append((char) 65533);
    }
}
