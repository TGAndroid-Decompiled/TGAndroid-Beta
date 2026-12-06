package defpackage;
public enum o3c extends m4c {
    public o3c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        int[] c = w1cVar.c(null, false);
        if (c == null) {
            w1cVar.f('&');
        } else {
            w1cVar.h(new String(c, 0, c.length));
        }
        w1cVar.c = m4c.c;
    }
}
