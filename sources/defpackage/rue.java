package defpackage;
public enum rue extends wue {
    public rue() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        String c;
        StringBuilder sb = gseVar.h;
        String[] strArr = yl1Var.h;
        char[] cArr = yl1Var.a;
        int p = yl1Var.p("]]>");
        if (p != -1) {
            c = yl1.c(cArr, strArr, yl1Var.e, p);
            yl1Var.e += p;
        } else {
            yl1Var.b();
            int i = yl1Var.e;
            c = yl1.c(cArr, strArr, i, yl1Var.c - i);
            yl1Var.e = yl1Var.c;
        }
        sb.append(c);
        if (!yl1Var.k("]]>") && !yl1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? k16Var = new k16(5, (byte) 2);
        k16Var.e = sb2;
        gseVar.g(k16Var);
        gseVar.c = wue.a;
    }
}
