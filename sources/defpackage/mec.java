package defpackage;
public enum mec extends lfc {
    public mec() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        lcc lccVar = vccVar.n;
        char d = qm1Var.d();
        kec kecVar = lfc.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    gdc gdcVar = lfc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            vccVar.m(this);
                            StringBuilder sb = lccVar.e;
                            sb.append("--");
                            sb.append(d);
                            vccVar.c = kecVar;
                            return;
                        }
                        vccVar.l(this);
                        vccVar.i();
                        vccVar.c = gdcVar;
                        return;
                    }
                    vccVar.i();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                lccVar.e.append('-');
                return;
            }
            vccVar.m(this);
            vccVar.c = lfc.q0;
            return;
        }
        vccVar.m(this);
        StringBuilder sb2 = lccVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        vccVar.c = kecVar;
    }
}
