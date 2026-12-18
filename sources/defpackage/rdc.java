package defpackage;
public enum rdc extends lfc {
    public rdc() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        int[] c = vccVar.c(null, false);
        if (c == null) {
            vccVar.f('&');
        } else {
            vccVar.h(new String(c, 0, c.length));
        }
        vccVar.c = lfc.a;
    }
}
