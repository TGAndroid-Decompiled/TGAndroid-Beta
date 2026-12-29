package defpackage;
public enum ete extends wue {
    public ete() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        bte bteVar = wue.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            gseVar.f(d);
                            gseVar.c = bteVar;
                            return;
                        }
                        gseVar.l(this);
                        gseVar.c = wue.a;
                        return;
                    }
                    gseVar.f(d);
                    gseVar.c = wue.f;
                    return;
                }
                gseVar.f(d);
                gseVar.c = wue.Y;
                return;
            }
            gseVar.f(d);
            return;
        }
        gseVar.m(this);
        gseVar.f((char) 65533);
        gseVar.c = bteVar;
    }
}
