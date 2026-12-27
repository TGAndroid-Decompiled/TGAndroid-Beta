package defpackage;
public enum bzd extends u0e {
    public bzd() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        zyd zydVar = u0e.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        eydVar.f(d);
                        eydVar.c = zydVar;
                        return;
                    }
                    eydVar.l(this);
                    eydVar.c = u0e.a;
                    return;
                }
                eydVar.f(d);
                eydVar.c = u0e.Y;
                return;
            }
            eydVar.f(d);
            eydVar.c = u0e.X;
            return;
        }
        eydVar.m(this);
        eydVar.f((char) 65533);
        eydVar.c = zydVar;
    }
}
