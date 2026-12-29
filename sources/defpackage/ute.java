package defpackage;
public enum ute extends wue {
    public ute() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d != 0) {
            if (d != '-') {
                rse rseVar = wue.a;
                if (d != '>') {
                    if (d != 65535) {
                        wreVar.e.append(d);
                        gseVar.c = vteVar;
                        return;
                    }
                    gseVar.l(this);
                    gseVar.i();
                    gseVar.c = rseVar;
                    return;
                }
                gseVar.m(this);
                gseVar.i();
                gseVar.c = rseVar;
                return;
            }
            gseVar.c = wue.m0;
            return;
        }
        gseVar.m(this);
        wreVar.e.append((char) 65533);
        gseVar.c = vteVar;
    }
}
