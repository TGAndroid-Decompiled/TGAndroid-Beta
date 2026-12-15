package defpackage;
public enum g5c extends a7c {
    public g5c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        int[] c = k4cVar.c(null, false);
        if (c == null) {
            k4cVar.f('&');
        } else {
            k4cVar.h(new String(c, 0, c.length));
        }
        k4cVar.c = a7c.a;
    }
}
