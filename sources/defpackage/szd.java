package defpackage;
public enum szd extends u0e {
    public szd() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char d = in1Var.d();
        tzd tzdVar = u0e.n0;
        if (d != 0) {
            if (d != '-') {
                pyd pydVar = u0e.a;
                if (d != '>') {
                    if (d != 65535) {
                        uxdVar.e.append(d);
                        eydVar.c = tzdVar;
                        return;
                    }
                    eydVar.l(this);
                    eydVar.i();
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.m(this);
                eydVar.i();
                eydVar.c = pydVar;
                return;
            }
            eydVar.c = u0e.m0;
            return;
        }
        eydVar.m(this);
        uxdVar.e.append((char) 65533);
        eydVar.c = tzdVar;
    }
}
