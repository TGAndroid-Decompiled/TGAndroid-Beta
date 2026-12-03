package defpackage;

import java.util.HashMap;
public final class ebc {
    public final qb0 a;
    public final String b;
    public final q54 c;
    public final v8c d;
    public final fbc e;

    public ebc(qb0 qb0Var, String str, q54 q54Var, v8c v8cVar, fbc fbcVar) {
        this.a = qb0Var;
        this.b = str;
        this.c = q54Var;
        this.d = v8cVar;
        this.e = fbcVar;
    }

    public final void a(ma0 ma0Var, gbc gbcVar) {
        v8c v8cVar = this.d;
        if (v8cVar != null) {
            fbc fbcVar = this.e;
            qe3 qe3Var = fbcVar.c;
            qb0 b = this.a.b(ma0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(fbcVar.a.e());
            obj.g = Long.valueOf(fbcVar.b.e());
            obj.a = this.b;
            obj.e = new m54(this.c, (byte[]) v8cVar.apply(ma0Var.b));
            obj.c = ma0Var.a;
            gb0 gb0Var = ma0Var.d;
            if (gb0Var != null) {
                obj.d = gb0Var.a;
            }
            qe3Var.b.execute(new cp1(qe3Var, b, gbcVar, obj.b(), (byte) 12));
            return;
        }
        g7d.j("Null transformer");
    }
}
