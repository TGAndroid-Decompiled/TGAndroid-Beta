package defpackage;
public enum o6c extends t6c {
    public o6c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = d4cVar.h;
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
        ?? t06Var = new t06(5, (byte) 2);
        t06Var.e = sb2;
        d4cVar.g(t06Var);
        d4cVar.c = t6c.a;
    }
}
