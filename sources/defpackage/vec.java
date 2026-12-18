package defpackage;
public enum vec extends lfc {
    public vec() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        char d = qm1Var.d();
        if (d != 0) {
            if (d != '\"') {
                gdc gdcVar = lfc.a;
                if (d != '>') {
                    if (d != 65535) {
                        mccVar.f.append(d);
                        return;
                    }
                    vccVar.l(this);
                    vccVar.j();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                vccVar.j();
                vccVar.c = gdcVar;
                return;
            }
            vccVar.c = lfc.z0;
            return;
        }
        vccVar.m(this);
        mccVar.f.append((char) 65533);
    }
}
