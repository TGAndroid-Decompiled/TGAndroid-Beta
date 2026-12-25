package defpackage;
public enum cgc extends hgc {
    public cgc() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String c;
        StringBuilder sb = rdcVar.h;
        String[] strArr = mn1Var.h;
        char[] cArr = mn1Var.a;
        int p = mn1Var.p("]]>");
        if (p != -1) {
            c = mn1.c(cArr, strArr, mn1Var.e, p);
            mn1Var.e += p;
        } else {
            mn1Var.b();
            int i = mn1Var.e;
            c = mn1.c(cArr, strArr, i, mn1Var.c - i);
            mn1Var.e = mn1Var.c;
        }
        sb.append(c);
        if (!mn1Var.k("]]>") && !mn1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? g76Var = new g76(5, (byte) 2);
        g76Var.e = sb2;
        rdcVar.g(g76Var);
        rdcVar.c = hgc.a;
    }
}
