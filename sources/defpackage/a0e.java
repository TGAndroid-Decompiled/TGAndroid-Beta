package defpackage;
public enum a0e extends u0e {
    public a0e() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        if (in1Var.o()) {
            vxdVar.e.append(in1Var.e());
            return;
        }
        char d = in1Var.d();
        if (d != 0) {
            if (d != ' ') {
                pyd pydVar = u0e.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            vxdVar.e.append(d);
                            return;
                        }
                    } else {
                        eydVar.l(this);
                        eydVar.j();
                        eydVar.c = pydVar;
                        return;
                    }
                } else {
                    eydVar.j();
                    eydVar.c = pydVar;
                    return;
                }
            }
            eydVar.c = u0e.u0;
            return;
        }
        eydVar.m(this);
        vxdVar.e.append((char) 65533);
    }
}
