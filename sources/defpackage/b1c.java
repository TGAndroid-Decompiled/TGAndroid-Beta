package defpackage;
public enum b1c extends v1c {
    public b1c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        if (wk1Var.o()) {
            wybVar.e.append(wk1Var.e());
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                qzb qzbVar = v1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            wybVar.e.append(d);
                            return;
                        }
                    } else {
                        fzbVar.l(this);
                        fzbVar.j();
                        fzbVar.c = qzbVar;
                        return;
                    }
                } else {
                    fzbVar.j();
                    fzbVar.c = qzbVar;
                    return;
                }
            }
            fzbVar.c = v1c.r0;
            return;
        }
        fzbVar.m(this);
        wybVar.e.append((char) 65533);
    }
}
