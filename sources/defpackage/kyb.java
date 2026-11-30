package defpackage;
public enum kyb extends izb {
    public kyb() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        int[] c = swbVar.c(null, false);
        if (c == null) {
            swbVar.f('&');
        } else {
            swbVar.h(new String(c, 0, c.length));
        }
        swbVar.c = izb.c;
    }
}
