package defpackage;

import j$.util.Objects;
public final class eu7 {
    public final jkc a;
    public final skc b;
    public final rkc c;
    public final hpc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ew4 h;

    public eu7(jkc jkcVar, skc skcVar, rkc rkcVar) {
        boolean z;
        hpc hpcVar;
        this.a = jkcVar;
        this.b = skcVar;
        this.c = rkcVar;
        int i = jkcVar.b;
        ew4 ew4Var = jkcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(ew4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(ew4Var.t)) {
            hpcVar = new hpc();
        } else {
            hpcVar = null;
        }
        this.d = hpcVar;
    }
}
