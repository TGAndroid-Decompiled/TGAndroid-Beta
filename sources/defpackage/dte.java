package defpackage;
public enum dte extends wue {
    public dte() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        bte bteVar = wue.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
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
                gseVar.c = wue.Y;
                return;
            }
            gseVar.f(d);
            gseVar.c = wue.X;
            return;
        }
        gseVar.m(this);
        gseVar.f((char) 65533);
        gseVar.c = bteVar;
    }
}
