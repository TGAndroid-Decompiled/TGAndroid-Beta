package defpackage;
public enum jec extends lfc {
    public jec() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        lcc lccVar = vccVar.n;
        char d = qm1Var.d();
        kec kecVar = lfc.n0;
        if (d != 0) {
            if (d != '-') {
                gdc gdcVar = lfc.a;
                if (d != '>') {
                    if (d != 65535) {
                        lccVar.e.append(d);
                        vccVar.c = kecVar;
                        return;
                    }
                    vccVar.l(this);
                    vccVar.i();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                vccVar.i();
                vccVar.c = gdcVar;
                return;
            }
            vccVar.c = lfc.m0;
            return;
        }
        vccVar.m(this);
        lccVar.e.append((char) 65533);
        vccVar.c = kecVar;
    }
}
