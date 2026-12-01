package defpackage;

import j$.util.Objects;
public final class kl7 {
    public final s6c a;
    public final b7c b;
    public final a7c c;
    public final ibc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public kq4 h;

    public kl7(s6c s6cVar, b7c b7cVar, a7c a7cVar) {
        boolean z;
        ibc ibcVar;
        this.a = s6cVar;
        this.b = b7cVar;
        this.c = a7cVar;
        int i = s6cVar.b;
        kq4 kq4Var = s6cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(kq4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(kq4Var.t)) {
            ibcVar = new ibc();
        } else {
            ibcVar = null;
        }
        this.d = ibcVar;
    }
}
