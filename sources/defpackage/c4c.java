package defpackage;
public enum c4c extends a5c {
    public c4c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        int[] c = k2cVar.c(null, false);
        if (c == null) {
            k2cVar.f('&');
        } else {
            k2cVar.h(new String(c, 0, c.length));
        }
        k2cVar.c = a5c.c;
    }
}
