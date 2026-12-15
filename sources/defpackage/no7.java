package defpackage;

import j$.util.Objects;
public final class no7 {
    public final zbc a;
    public final icc b;
    public final hcc c;
    public final rgc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public no7(zbc zbcVar, icc iccVar, hcc hccVar) {
        boolean z;
        rgc rgcVar;
        this.a = zbcVar;
        this.b = iccVar;
        this.c = hccVar;
        int i = zbcVar.b;
        is4 is4Var = zbcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(is4Var.t)) {
            rgcVar = new rgc();
        } else {
            rgcVar = null;
        }
        this.d = rgcVar;
    }
}
