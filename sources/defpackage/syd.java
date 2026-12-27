package defpackage;
public enum syd extends u0e {
    public syd() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.j()) {
            eydVar.l(this);
            eydVar.c = u0e.a;
            return;
        }
        char i = in1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    eydVar.h(in1Var.g('-', '<', 0));
                    return;
                } else {
                    eydVar.a(u0e.R);
                    return;
                }
            }
            eydVar.f('-');
            eydVar.a(u0e.P);
            return;
        }
        eydVar.m(this);
        in1Var.a();
        eydVar.f((char) 65533);
    }
}
