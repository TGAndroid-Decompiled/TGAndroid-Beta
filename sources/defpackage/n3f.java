package defpackage;
public enum n3f extends s3f {
    public n3f() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String c;
        StringBuilder sb = c1fVar.h;
        String[] strArr = fl1Var.h;
        char[] cArr = fl1Var.a;
        int p = fl1Var.p("]]>");
        if (p != -1) {
            c = fl1.c(cArr, strArr, fl1Var.e, p);
            fl1Var.e += p;
        } else {
            fl1Var.b();
            int i = fl1Var.e;
            c = fl1.c(cArr, strArr, i, fl1Var.c - i);
            fl1Var.e = fl1Var.c;
        }
        sb.append(c);
        if (!fl1Var.k("]]>") && !fl1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? zx5Var = new zx5(5, (byte) 2);
        zx5Var.e = sb2;
        c1fVar.g(zx5Var);
        c1fVar.c = s3f.a;
    }
}
