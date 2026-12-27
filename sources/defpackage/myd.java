package defpackage;
public enum myd extends u0e {
    public myd() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        if (d != '!') {
            if (d != '/') {
                eydVar.h("<");
                in1Var.q();
                eydVar.c = u0e.f;
                return;
            }
            eydVar.e();
            eydVar.c = u0e.K;
            return;
        }
        eydVar.h("<!");
        eydVar.c = u0e.M;
    }
}
