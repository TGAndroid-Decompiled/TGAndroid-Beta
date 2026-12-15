package defpackage;
public enum i5c extends c7c {
    public i5c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        int[] c = m4cVar.c(null, false);
        if (c == null) {
            m4cVar.f('&');
        } else {
            m4cVar.h(new String(c, 0, c.length));
        }
        m4cVar.c = c7c.a;
    }
}
