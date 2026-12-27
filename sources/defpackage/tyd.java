package defpackage;
public enum tyd extends u0e {
    public tyd() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.j()) {
            eydVar.l(this);
            eydVar.c = u0e.a;
            return;
        }
        char d = in1Var.d();
        syd sydVar = u0e.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    eydVar.f(d);
                    eydVar.c = sydVar;
                    return;
                }
                eydVar.c = u0e.R;
                return;
            }
            eydVar.f(d);
            eydVar.c = u0e.Q;
            return;
        }
        eydVar.m(this);
        eydVar.f((char) 65533);
        eydVar.c = sydVar;
    }
}
