package defpackage;
public enum mhc extends rhc {
    public mhc() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String c;
        StringBuilder sb = bfcVar.h;
        String[] strArr = on1Var.h;
        char[] cArr = on1Var.a;
        int p = on1Var.p("]]>");
        if (p != -1) {
            c = on1.c(cArr, strArr, on1Var.e, p);
            on1Var.e += p;
        } else {
            on1Var.b();
            int i = on1Var.e;
            c = on1.c(cArr, strArr, i, on1Var.c - i);
            on1Var.e = on1Var.c;
        }
        sb.append(c);
        if (!on1Var.k("]]>") && !on1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? j76Var = new j76(5, (byte) 2);
        j76Var.e = sb2;
        bfcVar.g(j76Var);
        bfcVar.c = rhc.a;
    }
}
