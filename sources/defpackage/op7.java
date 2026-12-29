package defpackage;

import j$.util.Objects;
public final class op7 {
    public final wze a;
    public final f0f b;
    public final e0f c;
    public final b5f d;
    public final boolean e;
    public final boolean f;
    public int g;
    public et4 h;

    public op7(wze wzeVar, f0f f0fVar, e0f e0fVar) {
        boolean z;
        b5f b5fVar;
        this.a = wzeVar;
        this.b = f0fVar;
        this.c = e0fVar;
        int i = wzeVar.b;
        et4 et4Var = wzeVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(et4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(et4Var.t)) {
            b5fVar = new b5f();
        } else {
            b5fVar = null;
        }
        this.d = b5fVar;
    }
}
