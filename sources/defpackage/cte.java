package defpackage;
public enum cte extends wue {
    public cte() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        int[] c = gseVar.c(null, false);
        if (c == null) {
            gseVar.f('&');
        } else {
            gseVar.h(new String(c, 0, c.length));
        }
        gseVar.c = wue.a;
    }
}
