package defpackage;
public enum v6c extends a7c {
    public v6c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = k4cVar.h;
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
        ?? v06Var = new v06(5, (byte) 2);
        v06Var.e = sb2;
        k4cVar.g(v06Var);
        k4cVar.c = a7c.a;
    }
}
