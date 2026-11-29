package defpackage;
public enum uyb extends szb {
    public uyb() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        int[] c = cxbVar.c(null, false);
        if (c == null) {
            cxbVar.f('&');
        } else {
            cxbVar.h(new String(c, 0, c.length));
        }
        cxbVar.c = szb.c;
    }
}
