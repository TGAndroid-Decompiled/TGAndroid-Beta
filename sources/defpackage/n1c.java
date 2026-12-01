package defpackage;
public enum n1c extends v1c {
    public n1c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\'') {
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
