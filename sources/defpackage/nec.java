package defpackage;
public enum nec extends hgc {
    public nec() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        int[] c = rdcVar.c(null, false);
        if (c == null) {
            rdcVar.f('&');
        } else {
            rdcVar.h(new String(c, 0, c.length));
        }
        rdcVar.c = hgc.a;
    }
}
