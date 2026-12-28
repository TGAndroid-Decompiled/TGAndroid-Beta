package defpackage;

import j$.util.Objects;
public final class jo7 {
    public final swe a;
    public final bxe b;
    public final axe c;
    public final j1f d;
    public final boolean e;
    public final boolean f;
    public int g;
    public dt4 h;

    public jo7(swe sweVar, bxe bxeVar, axe axeVar) {
        boolean z;
        j1f j1fVar;
        this.a = sweVar;
        this.b = bxeVar;
        this.c = axeVar;
        int i = sweVar.b;
        dt4 dt4Var = sweVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(dt4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(dt4Var.t)) {
            j1fVar = new j1f();
        } else {
            j1fVar = null;
        }
        this.d = j1fVar;
    }
}
