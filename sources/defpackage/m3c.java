package defpackage;
public enum m3c extends g5c {
    public m3c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        int[] c = q2cVar.c(null, false);
        if (c == null) {
            q2cVar.f('&');
        } else {
            q2cVar.h(new String(c, 0, c.length));
        }
        q2cVar.c = g5c.a;
    }
}
