package defpackage;

import j$.util.Objects;
public final class ho7 {
    public final obc a;
    public final xbc b;
    public final wbc c;
    public final ggc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public fs4 h;

    public ho7(obc obcVar, xbc xbcVar, wbc wbcVar) {
        boolean z;
        ggc ggcVar;
        this.a = obcVar;
        this.b = xbcVar;
        this.c = wbcVar;
        int i = obcVar.b;
        fs4 fs4Var = obcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(fs4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(fs4Var.t)) {
            ggcVar = new ggc();
        } else {
            ggcVar = null;
        }
        this.d = ggcVar;
    }
}
