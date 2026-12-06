package defpackage;
public enum h4c extends m4c {
    public h4c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String c;
        StringBuilder sb = w1cVar.h;
        String[] strArr = pl1Var.h;
        char[] cArr = pl1Var.a;
        int p = pl1Var.p("]]>");
        if (p != -1) {
            c = pl1.c(cArr, strArr, pl1Var.e, p);
            pl1Var.e += p;
        } else {
            pl1Var.b();
            int i = pl1Var.e;
            c = pl1.c(cArr, strArr, i, pl1Var.c - i);
            pl1Var.e = pl1Var.c;
        }
        sb.append(c);
        if (!pl1Var.k("]]>") && !pl1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? vy5Var = new vy5(5, (byte) 2);
        vy5Var.e = sb2;
        w1cVar.g(vy5Var);
        w1cVar.c = m4c.a;
    }
}
