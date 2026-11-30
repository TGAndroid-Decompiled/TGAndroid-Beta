package defpackage;

import j$.util.Objects;
public final class hj7 {
    public final g4c a;
    public final p4c b;
    public final o4c c;
    public final w8c d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ip4 h;

    public hj7(g4c g4cVar, p4c p4cVar, o4c o4cVar) {
        boolean z;
        w8c w8cVar;
        this.a = g4cVar;
        this.b = p4cVar;
        this.c = o4cVar;
        int i = g4cVar.b;
        ip4 ip4Var = g4cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(ip4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(ip4Var.t)) {
            w8cVar = new w8c();
        } else {
            w8cVar = null;
        }
        this.d = w8cVar;
    }
}
