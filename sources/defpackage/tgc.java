package defpackage;
public enum tgc extends rhc {
    public tgc() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        int[] c = bfcVar.c(null, false);
        if (c == null) {
            bfcVar.f('&');
        } else {
            bfcVar.h(new String(c, 0, c.length));
        }
        bfcVar.c = rhc.c;
    }
}
