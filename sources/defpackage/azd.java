package defpackage;
public enum azd extends u0e {
    public azd() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        int[] c = eydVar.c(null, false);
        if (c == null) {
            eydVar.f('&');
        } else {
            eydVar.h(new String(c, 0, c.length));
        }
        eydVar.c = u0e.a;
    }
}
