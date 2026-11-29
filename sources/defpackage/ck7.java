package defpackage;

import j$.util.Objects;
public final class ck7 {
    public final q4c a;
    public final z4c b;
    public final y4c c;
    public final h9c d;
    public final boolean e;
    public final boolean f;
    public int g;
    public np4 h;

    public ck7(q4c q4cVar, z4c z4cVar, y4c y4cVar) {
        boolean z;
        h9c h9cVar;
        this.a = q4cVar;
        this.b = z4cVar;
        this.c = y4cVar;
        int i = q4cVar.b;
        np4 np4Var = q4cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(np4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(np4Var.t)) {
            h9cVar = new h9c();
        } else {
            h9cVar = null;
        }
        this.d = h9cVar;
    }
}
