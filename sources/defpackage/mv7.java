package defpackage;

import j$.util.Objects;
public final class mv7 {
    public final r5e a;
    public final a6e b;
    public final z5e c;
    public final qae d;
    public final boolean e;
    public final boolean f;
    public int g;
    public cx4 h;

    public mv7(r5e r5eVar, a6e a6eVar, z5e z5eVar) {
        boolean z;
        qae qaeVar;
        this.a = r5eVar;
        this.b = a6eVar;
        this.c = z5eVar;
        int i = r5eVar.b;
        cx4 cx4Var = r5eVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(cx4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(cx4Var.t)) {
            qaeVar = new qae();
        } else {
            qaeVar = null;
        }
        this.d = qaeVar;
    }
}
