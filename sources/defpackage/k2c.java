package defpackage;
public enum k2c extends p2c {
    public k2c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String c;
        StringBuilder sb = zzbVar.h;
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
        ?? ey5Var = new ey5(5, (byte) 2);
        ey5Var.e = sb2;
        zzbVar.g(ey5Var);
        zzbVar.c = p2c.a;
    }
}
