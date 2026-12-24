package defpackage;
public enum qgc extends rhc {
    public qgc() {
        super("Comment", 46);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char i = on1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    recVar.e.append(on1Var.g('-', 0));
                    return;
                }
                bfcVar.l(this);
                bfcVar.i();
                bfcVar.c = rhc.a;
                return;
            }
            bfcVar.a(rhc.o0);
            return;
        }
        bfcVar.m(this);
        on1Var.a();
        recVar.e.append((char) 65533);
    }
}
