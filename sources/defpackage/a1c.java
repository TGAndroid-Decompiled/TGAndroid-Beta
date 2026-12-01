package defpackage;
public enum a1c extends v1c {
    public a1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        boolean o = wk1Var.o();
        b1c b1cVar = v1c.q0;
        if (o) {
            wybVar.s();
            fzbVar.c = b1cVar;
            return;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        wybVar.s();
                        wybVar.e.append(d);
                        fzbVar.c = b1cVar;
                        return;
                    }
                    return;
                }
                fzbVar.l(this);
                wybVar.s();
                fzbVar.j();
                fzbVar.c = v1c.a;
                return;
            }
            return;
        }
        fzbVar.m(this);
        wybVar.s();
        wybVar.e.append((char) 65533);
        fzbVar.c = b1cVar;
    }
}
