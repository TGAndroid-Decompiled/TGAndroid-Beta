package defpackage;
public enum b5c extends g5c {
    public b5c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = q2cVar.h;
        String[] strArr = ul1Var.h;
        char[] cArr = ul1Var.a;
        int p = ul1Var.p("]]>");
        if (p != -1) {
            c = ul1.c(cArr, strArr, ul1Var.e, p);
            ul1Var.e += p;
        } else {
            ul1Var.b();
            int i = ul1Var.e;
            c = ul1.c(cArr, strArr, i, ul1Var.c - i);
            ul1Var.e = ul1Var.c;
        }
        sb.append(c);
        if (!ul1Var.k("]]>") && !ul1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? zz5Var = new zz5(5, (byte) 2);
        zz5Var.e = sb2;
        q2cVar.g(zz5Var);
        q2cVar.c = g5c.a;
    }
}
