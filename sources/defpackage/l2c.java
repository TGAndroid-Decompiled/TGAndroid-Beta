package defpackage;
public enum l2c extends q2c {
    public l2c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String c;
        StringBuilder sb = a0cVar.h;
        String[] strArr = jl1Var.h;
        char[] cArr = jl1Var.a;
        int p = jl1Var.p("]]>");
        if (p != -1) {
            c = jl1.c(cArr, strArr, jl1Var.e, p);
            jl1Var.e += p;
        } else {
            jl1Var.b();
            int i = jl1Var.e;
            c = jl1.c(cArr, strArr, i, jl1Var.c - i);
            jl1Var.e = jl1Var.c;
        }
        sb.append(c);
        if (!jl1Var.k("]]>") && !jl1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? fy5Var = new fy5(5, (byte) 2);
        fy5Var.e = sb2;
        a0cVar.g(fy5Var);
        a0cVar.c = q2c.a;
    }
}
