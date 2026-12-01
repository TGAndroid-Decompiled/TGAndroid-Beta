package defpackage;
public enum q1c extends v1c {
    public q1c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String c;
        StringBuilder sb = fzbVar.h;
        String[] strArr = wk1Var.h;
        char[] cArr = wk1Var.a;
        int p = wk1Var.p("]]>");
        if (p != -1) {
            c = wk1.c(cArr, strArr, wk1Var.e, p);
            wk1Var.e += p;
        } else {
            wk1Var.b();
            int i = wk1Var.e;
            c = wk1.c(cArr, strArr, i, wk1Var.c - i);
            wk1Var.e = wk1Var.c;
        }
        sb.append(c);
        if (!wk1Var.k("]]>") && !wk1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? lx5Var = new lx5(5, (byte) 2);
        lx5Var.e = sb2;
        fzbVar.g(lx5Var);
        fzbVar.c = v1c.a;
    }
}
