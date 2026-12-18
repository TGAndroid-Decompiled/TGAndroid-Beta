package defpackage;
public enum qec extends lfc {
    public qec() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        boolean o = qm1Var.o();
        rec recVar = lfc.t0;
        if (o) {
            mccVar.s();
            vccVar.c = recVar;
            return;
        }
        char d = qm1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        mccVar.s();
                        mccVar.e.append(d);
                        vccVar.c = recVar;
                        return;
                    }
                    return;
                }
                vccVar.l(this);
                mccVar.s();
                vccVar.j();
                vccVar.c = lfc.a;
                return;
            }
            return;
        }
        vccVar.m(this);
        mccVar.s();
        mccVar.e.append((char) 65533);
        vccVar.c = recVar;
    }
}
