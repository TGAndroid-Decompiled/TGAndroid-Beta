package defpackage;
public enum p0e extends u0e {
    public p0e() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        String c;
        StringBuilder sb = eydVar.h;
        String[] strArr = in1Var.h;
        char[] cArr = in1Var.a;
        int p = in1Var.p("]]>");
        if (p != -1) {
            c = in1.c(cArr, strArr, in1Var.e, p);
            in1Var.e += p;
        } else {
            in1Var.b();
            int i = in1Var.e;
            c = in1.c(cArr, strArr, i, in1Var.c - i);
            in1Var.e = in1Var.c;
        }
        sb.append(c);
        if (!in1Var.k("]]>") && !in1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? b76Var = new b76(5, (byte) 2);
        b76Var.e = sb2;
        eydVar.g(b76Var);
        eydVar.c = u0e.a;
    }
}
