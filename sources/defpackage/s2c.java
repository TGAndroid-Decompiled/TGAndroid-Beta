package defpackage;
public enum s2c extends m4c {
    public s2c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        int[] c = w1cVar.c(null, false);
        if (c == null) {
            w1cVar.f('&');
        } else {
            w1cVar.h(new String(c, 0, c.length));
        }
        w1cVar.c = m4c.a;
    }
}
