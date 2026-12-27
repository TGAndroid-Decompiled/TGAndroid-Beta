package defpackage;
public enum f0e extends u0e {
    public f0e() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        char d = in1Var.d();
        if (d != 0) {
            if (d != '\'') {
                pyd pydVar = u0e.a;
                if (d != '>') {
                    if (d != 65535) {
                        vxdVar.f.append(d);
                        return;
                    }
                    eydVar.l(this);
                    eydVar.j();
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.m(this);
                eydVar.j();
                eydVar.c = pydVar;
                return;
            }
            eydVar.c = u0e.z0;
            return;
        }
        eydVar.m(this);
        vxdVar.f.append((char) 65533);
    }
}
