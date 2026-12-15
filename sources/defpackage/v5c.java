package defpackage;
public enum v5c extends t6c {
    public v5c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        int[] c = d4cVar.c(null, false);
        if (c == null) {
            d4cVar.f('&');
        } else {
            d4cVar.h(new String(c, 0, c.length));
        }
        d4cVar.c = t6c.c;
    }
}
