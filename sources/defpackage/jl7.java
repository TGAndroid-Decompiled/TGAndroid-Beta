package defpackage;

import j$.util.Objects;
public final class jl7 {
    public final p6c a;
    public final y6c b;
    public final x6c c;
    public final fbc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public jq4 h;

    public jl7(p6c p6cVar, y6c y6cVar, x6c x6cVar) {
        boolean z;
        fbc fbcVar;
        this.a = p6cVar;
        this.b = y6cVar;
        this.c = x6cVar;
        int i = p6cVar.b;
        jq4 jq4Var = p6cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(jq4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(jq4Var.t)) {
            fbcVar = new fbc();
        } else {
            fbcVar = null;
        }
        this.d = fbcVar;
    }
}
