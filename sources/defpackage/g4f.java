package defpackage;

import java.util.HashMap;
public final class g4f {
    public final vc0 a;
    public final String b;
    public final w64 c;
    public final g1f d;
    public final h4f e;

    public g4f(vc0 vc0Var, String str, w64 w64Var, g1f g1fVar, h4f h4fVar) {
        this.a = vc0Var;
        this.b = str;
        this.c = w64Var;
        this.d = g1fVar;
        this.e = h4fVar;
    }

    public final void a(rb0 rb0Var, i4f i4fVar) {
        g1f g1fVar = this.d;
        if (g1fVar != null) {
            h4f h4fVar = this.e;
            lf3 lf3Var = h4fVar.c;
            vc0 b = this.a.b(rb0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(h4fVar.a.f());
            obj.g = Long.valueOf(h4fVar.b.f());
            obj.a = this.b;
            obj.e = new p64(this.c, (byte[]) g1fVar.apply(rb0Var.b));
            obj.c = rb0Var.a;
            lc0 lc0Var = rb0Var.d;
            if (lc0Var != null) {
                obj.d = lc0Var.a;
            }
            lf3Var.b.execute(new qp1(lf3Var, b, i4fVar, obj.b(), (byte) 12));
            return;
        }
        i3g.j("Null transformer");
    }
}
