package defpackage;

import j$.util.Objects;
public final class ko7 {
    public final vbc a;
    public final ecc b;
    public final dcc c;
    public final ngc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public hs4 h;

    public ko7(vbc vbcVar, ecc eccVar, dcc dccVar) {
        boolean z;
        ngc ngcVar;
        this.a = vbcVar;
        this.b = eccVar;
        this.c = dccVar;
        int i = vbcVar.b;
        hs4 hs4Var = vbcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(hs4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(hs4Var.t)) {
            ngcVar = new ngc();
        } else {
            ngcVar = null;
        }
        this.d = ngcVar;
    }
}
