package defpackage;
public enum oec extends lfc {
    public oec() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = lccVar.e;
                        sb.append("--!");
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
            lccVar.e.append("--!");
            vccVar.c = lfc.o0;
            return;
        }
        vccVar.m(this);
        StringBuilder sb2 = lccVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        vccVar.c = kecVar;
    }
}
