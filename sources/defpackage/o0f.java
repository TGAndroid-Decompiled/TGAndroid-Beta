package defpackage;

import java.util.HashMap;
public final class o0f {
    public final vc0 a;
    public final String b;
    public final v64 c;
    public final dye d;
    public final p0f e;

    public o0f(vc0 vc0Var, String str, v64 v64Var, dye dyeVar, p0f p0fVar) {
        this.a = vc0Var;
        this.b = str;
        this.c = v64Var;
        this.d = dyeVar;
        this.e = p0fVar;
    }

    public final void a(rb0 rb0Var, q0f q0fVar) {
        dye dyeVar = this.d;
        if (dyeVar != null) {
            p0f p0fVar = this.e;
            kf3 kf3Var = p0fVar.c;
            vc0 b = this.a.b(rb0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(p0fVar.a.f());
            obj.g = Long.valueOf(p0fVar.b.f());
            obj.a = this.b;
            obj.e = new o64(this.c, (byte[]) dyeVar.apply(rb0Var.b));
            obj.c = rb0Var.a;
            lc0 lc0Var = rb0Var.d;
            if (lc0Var != null) {
                obj.d = lc0Var.a;
            }
            kf3Var.b.execute(new mp1(kf3Var, b, q0fVar, obj.b(), (byte) 12));
            return;
        }
        i1g.h("Null transformer");
    }
}
