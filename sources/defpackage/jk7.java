package defpackage;

import j$.util.Objects;
public final class jk7 {
    public final n5c a;
    public final w5c b;
    public final v5c c;
    public final dac d;
    public final boolean e;
    public final boolean f;
    public int g;
    public np4 h;

    public jk7(n5c n5cVar, w5c w5cVar, v5c v5cVar) {
        boolean z;
        dac dacVar;
        this.a = n5cVar;
        this.b = w5cVar;
        this.c = v5cVar;
        int i = n5cVar.b;
        np4 np4Var = n5cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(np4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(np4Var.t)) {
            dacVar = new dac();
        } else {
            dacVar = null;
        }
        this.d = dacVar;
    }
}
