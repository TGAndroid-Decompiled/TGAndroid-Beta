package defpackage;

import j$.util.Objects;
public final class am7 {
    public final n7c a;
    public final w7c b;
    public final v7c c;
    public final ecc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public er4 h;

    public am7(n7c n7cVar, w7c w7cVar, v7c v7cVar) {
        boolean z;
        ecc eccVar;
        this.a = n7cVar;
        this.b = w7cVar;
        this.c = v7cVar;
        int i = n7cVar.b;
        er4 er4Var = n7cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(er4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(er4Var.t)) {
            eccVar = new ecc();
        } else {
            eccVar = null;
        }
        this.d = eccVar;
    }
}
