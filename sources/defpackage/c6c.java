package defpackage;
public enum c6c extends a7c {
    public c6c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        int[] c = k4cVar.c(null, false);
        if (c == null) {
            k4cVar.f('&');
        } else {
            k4cVar.h(new String(c, 0, c.length));
        }
        k4cVar.c = a7c.c;
    }
}
