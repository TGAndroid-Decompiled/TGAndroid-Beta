package defpackage;
public enum k0c extends p0c {
    public k0c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String c;
        StringBuilder sb = zxbVar.h;
        String[] strArr = kk1Var.h;
        char[] cArr = kk1Var.a;
        int p = kk1Var.p("]]>");
        if (p != -1) {
            c = kk1.c(cArr, strArr, kk1Var.e, p);
            kk1Var.e += p;
        } else {
            kk1Var.b();
            int i = kk1Var.e;
            c = kk1.c(cArr, strArr, i, kk1Var.c - i);
            kk1Var.e = kk1Var.c;
        }
        sb.append(c);
        if (!kk1Var.k("]]>") && !kk1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? mw5Var = new mw5(5, (byte) 2);
        mw5Var.e = sb2;
        zxbVar.g(mw5Var);
        zxbVar.c = p0c.a;
    }
}
