package defpackage;
public enum g3c extends a5c {
    public g3c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        int[] c = k2cVar.c(null, false);
        if (c == null) {
            k2cVar.f('&');
        } else {
            k2cVar.h(new String(c, 0, c.length));
        }
        k2cVar.c = a5c.a;
    }
}
