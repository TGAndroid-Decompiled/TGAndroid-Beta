package defpackage;
public enum i4c extends g5c {
    public i4c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        int[] c = q2cVar.c(null, false);
        if (c == null) {
            q2cVar.f('&');
        } else {
            q2cVar.h(new String(c, 0, c.length));
        }
        q2cVar.c = g5c.c;
    }
}
