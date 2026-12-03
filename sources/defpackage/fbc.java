package defpackage;

import java.util.HashMap;
public final class fbc {
    public final rb0 a;
    public final String b;
    public final r54 c;
    public final w8c d;
    public final gbc e;

    public fbc(rb0 rb0Var, String str, r54 r54Var, w8c w8cVar, gbc gbcVar) {
        this.a = rb0Var;
        this.b = str;
        this.c = r54Var;
        this.d = w8cVar;
        this.e = gbcVar;
    }

    public final void a(na0 na0Var, hbc hbcVar) {
        w8c w8cVar = this.d;
        if (w8cVar != null) {
            gbc gbcVar = this.e;
            re3 re3Var = gbcVar.c;
            rb0 b = this.a.b(na0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(gbcVar.a.e());
            obj.g = Long.valueOf(gbcVar.b.e());
            obj.a = this.b;
            obj.e = new n54(this.c, (byte[]) w8cVar.apply(na0Var.b));
            obj.c = na0Var.a;
            hb0 hb0Var = na0Var.d;
            if (hb0Var != null) {
                obj.d = hb0Var.a;
            }
            re3Var.b.execute(new ep1(re3Var, b, hbcVar, obj.b(), (byte) 12));
            return;
        }
        h7d.j("Null transformer");
    }
}
