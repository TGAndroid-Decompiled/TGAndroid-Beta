package defpackage;

import j$.util.Objects;
public final class lm7 {
    public final b9c a;
    public final k9c b;
    public final j9c c;
    public final tdc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public mr4 h;

    public lm7(b9c b9cVar, k9c k9cVar, j9c j9cVar) {
        boolean z;
        tdc tdcVar;
        this.a = b9cVar;
        this.b = k9cVar;
        this.c = j9cVar;
        int i = b9cVar.b;
        mr4 mr4Var = b9cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(mr4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(mr4Var.t)) {
            tdcVar = new tdc();
        } else {
            tdcVar = null;
        }
        this.d = tdcVar;
    }
}
