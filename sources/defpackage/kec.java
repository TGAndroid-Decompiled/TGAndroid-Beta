package defpackage;
public enum kec extends lfc {
    public kec() {
        super("Comment", 46);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        lcc lccVar = vccVar.n;
        char i = qm1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    lccVar.e.append(qm1Var.g('-', 0));
                    return;
                }
                vccVar.l(this);
                vccVar.i();
                vccVar.c = lfc.a;
                return;
            }
            vccVar.a(lfc.o0);
            return;
        }
        vccVar.m(this);
        qm1Var.a();
        lccVar.e.append((char) 65533);
    }
}
