package defpackage;
public enum f1c extends v1c {
    public f1c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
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
                        wybVar.f.append(d);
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
            fzbVar.c = v1c.w0;
            return;
        }
        fzbVar.m(this);
        wybVar.f.append((char) 65533);
    }
}
