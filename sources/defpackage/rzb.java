package defpackage;
public enum rzb extends p0c {
    public rzb() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        int[] c = zxbVar.c(null, false);
        if (c == null) {
            zxbVar.f('&');
        } else {
            zxbVar.h(new String(c, 0, c.length));
        }
        zxbVar.c = p0c.c;
    }
}
