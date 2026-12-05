package defpackage;
public enum h3c extends f4c {
    public h3c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        int[] c = p1cVar.c(null, false);
        if (c == null) {
            p1cVar.f('&');
        } else {
            p1cVar.h(new String(c, 0, c.length));
        }
        p1cVar.c = f4c.c;
    }
}
