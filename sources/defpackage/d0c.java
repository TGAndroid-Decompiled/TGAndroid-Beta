package defpackage;
public enum d0c extends x1c {
    public d0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        int[] c = hzbVar.c(null, false);
        if (c == null) {
            hzbVar.f('&');
        } else {
            hzbVar.h(new String(c, 0, c.length));
        }
        hzbVar.c = x1c.a;
    }
}
