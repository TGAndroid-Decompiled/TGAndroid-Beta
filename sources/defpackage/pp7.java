package defpackage;

import j$.util.Objects;
public final class pp7 {
    public final oec a;
    public final xec b;
    public final wec c;
    public final gjc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public pp7(oec oecVar, xec xecVar, wec wecVar) {
        boolean z;
        gjc gjcVar;
        this.a = oecVar;
        this.b = xecVar;
        this.c = wecVar;
        int i = oecVar.b;
        is4 is4Var = oecVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(is4Var.t)) {
            gjcVar = new gjc();
        } else {
            gjcVar = null;
        }
        this.d = gjcVar;
    }
}
