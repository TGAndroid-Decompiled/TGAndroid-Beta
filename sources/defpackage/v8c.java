package defpackage;
public enum v8c extends t9c {
    public v8c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        int[] c = d7cVar.c(null, false);
        if (c == null) {
            d7cVar.f('&');
        } else {
            d7cVar.h(new String(c, 0, c.length));
        }
        d7cVar.c = t9c.c;
    }
}
