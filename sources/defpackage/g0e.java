package defpackage;
public enum g0e extends u0e {
    public g0e() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    pyd pydVar = u0e.a;
                    if (d != '>') {
                        if (d != 65535) {
                            eydVar.m(this);
                            eydVar.c = u0e.G0;
                            return;
                        }
                        eydVar.l(this);
                        eydVar.j();
                        eydVar.c = pydVar;
                        return;
                    }
                    eydVar.j();
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.m(this);
                eydVar.c = u0e.E0;
                return;
            }
            eydVar.m(this);
            eydVar.c = u0e.D0;
            return;
        }
        eydVar.c = u0e.A0;
    }
}
