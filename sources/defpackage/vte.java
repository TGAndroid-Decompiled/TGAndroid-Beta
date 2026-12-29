package defpackage;
public enum vte extends wue {
    public vte() {
        super("Comment", 46);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char i = yl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    wreVar.e.append(yl1Var.g('-', 0));
                    return;
                }
                gseVar.l(this);
                gseVar.i();
                gseVar.c = wue.a;
                return;
            }
            gseVar.a(wue.o0);
            return;
        }
        gseVar.m(this);
        yl1Var.a();
        wreVar.e.append((char) 65533);
    }
}
