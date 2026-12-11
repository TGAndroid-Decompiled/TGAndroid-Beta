package defpackage;

import j$.util.Objects;
public final class kn7 {
    public final v9c a;
    public final eac b;
    public final dac c;
    public final nec d;
    public final boolean e;
    public final boolean f;
    public int g;
    public sr4 h;

    public kn7(v9c v9cVar, eac eacVar, dac dacVar) {
        boolean z;
        nec necVar;
        this.a = v9cVar;
        this.b = eacVar;
        this.c = dacVar;
        int i = v9cVar.b;
        sr4 sr4Var = v9cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(sr4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(sr4Var.t)) {
            necVar = new nec();
        } else {
            necVar = null;
        }
        this.d = necVar;
    }
}
