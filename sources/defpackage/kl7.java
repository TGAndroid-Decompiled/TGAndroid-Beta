package defpackage;

import j$.util.Objects;
public final class kl7 {
    public final u6c a;
    public final d7c b;
    public final c7c c;
    public final lbc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public jq4 h;

    public kl7(u6c u6cVar, d7c d7cVar, c7c c7cVar) {
        boolean z;
        lbc lbcVar;
        this.a = u6cVar;
        this.b = d7cVar;
        this.c = c7cVar;
        int i = u6cVar.b;
        jq4 jq4Var = u6cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(jq4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(jq4Var.t)) {
            lbcVar = new lbc();
        } else {
            lbcVar = null;
        }
        this.d = lbcVar;
    }
}
