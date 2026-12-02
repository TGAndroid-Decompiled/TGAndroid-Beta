package defpackage;

import java.util.HashMap;
public final class fbc {
    public final qb0 a;
    public final String b;
    public final q54 c;
    public final w8c d;
    public final gbc e;

    public fbc(qb0 qb0Var, String str, q54 q54Var, w8c w8cVar, gbc gbcVar) {
        this.a = qb0Var;
        this.b = str;
        this.c = q54Var;
        this.d = w8cVar;
        this.e = gbcVar;
    }

    public final void a(ma0 ma0Var, hbc hbcVar) {
        w8c w8cVar = this.d;
        if (w8cVar != null) {
            gbc gbcVar = this.e;
            qe3 qe3Var = gbcVar.c;
            qb0 b = this.a.b(ma0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(gbcVar.a.e());
            obj.g = Long.valueOf(gbcVar.b.e());
            obj.a = this.b;
            obj.e = new m54(this.c, (byte[]) w8cVar.apply(ma0Var.b));
            obj.c = ma0Var.a;
            gb0 gb0Var = ma0Var.d;
            if (gb0Var != null) {
                obj.d = gb0Var.a;
            }
            qe3Var.b.execute(new cp1(qe3Var, b, hbcVar, obj.b(), (byte) 12));
            return;
        }
        h7d.j("Null transformer");
    }
}
