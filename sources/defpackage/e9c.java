package defpackage;

import java.util.HashMap;
public final class e9c {
    public final ta0 a;
    public final String b;
    public final z34 c;
    public final w6c d;
    public final f9c e;

    public e9c(ta0 ta0Var, String str, z34 z34Var, w6c w6cVar, f9c f9cVar) {
        this.a = ta0Var;
        this.b = str;
        this.c = z34Var;
        this.d = w6cVar;
        this.e = f9cVar;
    }

    public final void a(p90 p90Var, g9c g9cVar) {
        w6c w6cVar = this.d;
        if (w6cVar != null) {
            f9c f9cVar = this.e;
            dd3 dd3Var = f9cVar.c;
            ta0 b = this.a.b(p90Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(f9cVar.a.e());
            obj.g = Long.valueOf(f9cVar.b.e());
            obj.a = this.b;
            obj.e = new v34(this.c, (byte[]) w6cVar.apply(p90Var.b));
            obj.c = p90Var.a;
            ja0 ja0Var = p90Var.d;
            if (ja0Var != null) {
                obj.d = ja0Var.a;
            }
            dd3Var.b.execute(new co1(dd3Var, b, g9cVar, obj.b(), (byte) 12));
            return;
        }
        p4d.j("Null transformer");
    }
}
