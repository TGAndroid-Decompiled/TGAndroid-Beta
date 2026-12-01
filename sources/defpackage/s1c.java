package defpackage;
public enum s1c extends x1c {
    public s1c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String c;
        StringBuilder sb = hzbVar.h;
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
        ?? kx5Var = new kx5(5, (byte) 2);
        kx5Var.e = sb2;
        hzbVar.g(kx5Var);
        hzbVar.c = x1c.a;
    }
}
