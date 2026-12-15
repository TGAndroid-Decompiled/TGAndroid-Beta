package defpackage;

import j$.util.Objects;
public final class lo7 {
    public final xbc a;
    public final gcc b;
    public final fcc c;
    public final pgc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public lo7(xbc xbcVar, gcc gccVar, fcc fccVar) {
        boolean z;
        pgc pgcVar;
        this.a = xbcVar;
        this.b = gccVar;
        this.c = fccVar;
        int i = xbcVar.b;
        is4 is4Var = xbcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(is4Var.t)) {
            pgcVar = new pgc();
        } else {
            pgcVar = null;
        }
        this.d = pgcVar;
    }
}
