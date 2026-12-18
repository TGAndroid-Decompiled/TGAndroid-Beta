package defpackage;
public enum gfc extends lfc {
    public gfc() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String c;
        StringBuilder sb = vccVar.h;
        String[] strArr = qm1Var.h;
        char[] cArr = qm1Var.a;
        int p = qm1Var.p("]]>");
        if (p != -1) {
            c = qm1.c(cArr, strArr, qm1Var.e, p);
            qm1Var.e += p;
        } else {
            qm1Var.b();
            int i = qm1Var.e;
            c = qm1.c(cArr, strArr, i, qm1Var.c - i);
            qm1Var.e = qm1Var.c;
        }
        sb.append(c);
        if (!qm1Var.k("]]>") && !qm1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? b66Var = new b66(5, (byte) 2);
        b66Var.e = sb2;
        vccVar.g(b66Var);
        vccVar.c = lfc.a;
    }
}
