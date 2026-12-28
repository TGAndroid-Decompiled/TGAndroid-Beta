package defpackage;
public enum qre extends vre {
    public qre() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String c;
        StringBuilder sb = fpeVar.h;
        String[] strArr = xl1Var.h;
        char[] cArr = xl1Var.a;
        int p = xl1Var.p("]]>");
        if (p != -1) {
            c = xl1.c(cArr, strArr, xl1Var.e, p);
            xl1Var.e += p;
        } else {
            xl1Var.b();
            int i = xl1Var.e;
            c = xl1.c(cArr, strArr, i, xl1Var.c - i);
            xl1Var.e = xl1Var.c;
        }
        sb.append(c);
        if (!xl1Var.k("]]>") && !xl1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? j16Var = new j16(5, (byte) 2);
        j16Var.e = sb2;
        fpeVar.g(j16Var);
        fpeVar.c = vre.a;
    }
}
