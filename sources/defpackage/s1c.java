package defpackage;
public enum s1c extends q2c {
    public s1c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        int[] c = a0cVar.c(null, false);
        if (c == null) {
            a0cVar.f('&');
        } else {
            a0cVar.h(new String(c, 0, c.length));
        }
        a0cVar.c = q2c.c;
    }
}
