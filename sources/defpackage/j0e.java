package defpackage;
public enum j0e extends u0e {
    public j0e() {
        super("AfterDoctypeSystemKeyword", 60);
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
                            eydVar.j();
                            return;
                        }
                        eydVar.l(this);
                        eydVar.j();
                        eydVar.c = pydVar;
                        return;
                    }
                    eydVar.m(this);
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
        eydVar.c = u0e.C0;
    }
}
