package defpackage;
public enum e6c extends c7c {
    public e6c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        int[] c = m4cVar.c(null, false);
        if (c == null) {
            m4cVar.f('&');
        } else {
            m4cVar.h(new String(c, 0, c.length));
        }
        m4cVar.c = c7c.c;
    }
}
