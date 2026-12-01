package defpackage;
public enum b0c extends v1c {
    public b0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        int[] c = fzbVar.c(null, false);
        if (c == null) {
            fzbVar.f('&');
        } else {
            fzbVar.h(new String(c, 0, c.length));
        }
        fzbVar.c = v1c.a;
    }
}
