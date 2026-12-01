package defpackage;
public enum u0c extends s1c {
    public u0c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        int[] c = czbVar.c(null, false);
        if (c == null) {
            czbVar.f('&');
        } else {
            czbVar.h(new String(c, 0, c.length));
        }
        czbVar.c = s1c.c;
    }
}
