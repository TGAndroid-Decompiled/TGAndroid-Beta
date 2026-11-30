package defpackage;
public enum dzb extends izb {
    public dzb() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String c;
        StringBuilder sb = swbVar.h;
        String[] strArr = kk1Var.h;
        char[] cArr = kk1Var.a;
        int p = kk1Var.p("]]>");
        if (p != -1) {
            c = kk1.c(cArr, strArr, kk1Var.e, p);
            kk1Var.e += p;
        } else {
            kk1Var.b();
            int i = kk1Var.e;
            c = kk1.c(cArr, strArr, i, kk1Var.c - i);
            kk1Var.e = kk1Var.c;
        }
        sb.append(c);
        if (!kk1Var.k("]]>") && !kk1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? jv5Var = new jv5(5, (byte) 2);
        jv5Var.e = sb2;
        swbVar.g(jv5Var);
        swbVar.c = izb.a;
    }
}
