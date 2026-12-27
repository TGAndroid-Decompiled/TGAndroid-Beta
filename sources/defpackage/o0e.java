package defpackage;
public enum o0e extends u0e {
    public o0e() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        pyd pydVar = u0e.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            eydVar.j();
            eydVar.c = pydVar;
            return;
        }
        eydVar.j();
        eydVar.c = pydVar;
    }
}
