package defpackage;

import j$.util.Objects;
public final class rm7 {
    public final h9c a;
    public final q9c b;
    public final p9c c;
    public final ydc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public or4 h;

    public rm7(h9c h9cVar, q9c q9cVar, p9c p9cVar) {
        boolean z;
        ydc ydcVar;
        this.a = h9cVar;
        this.b = q9cVar;
        this.c = p9cVar;
        int i = h9cVar.b;
        or4 or4Var = h9cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(or4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(or4Var.t)) {
            ydcVar = new ydc();
        } else {
            ydcVar = null;
        }
        this.d = ydcVar;
    }
}
