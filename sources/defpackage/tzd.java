package defpackage;
public enum tzd extends u0e {
    public tzd() {
        super("Comment", 46);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char i = in1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    uxdVar.e.append(in1Var.g('-', 0));
                    return;
                }
                eydVar.l(this);
                eydVar.i();
                eydVar.c = u0e.a;
                return;
            }
            eydVar.a(u0e.o0);
            return;
        }
        eydVar.m(this);
        in1Var.a();
        uxdVar.e.append((char) 65533);
    }
}
