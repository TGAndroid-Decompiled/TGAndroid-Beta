package defpackage;

import java.util.HashMap;
public final class ndc {
    public final bc0 a;
    public final String b;
    public final x54 c;
    public final ebc d;
    public final pdc e;

    public ndc(bc0 bc0Var, String str, x54 x54Var, ebc ebcVar, pdc pdcVar) {
        this.a = bc0Var;
        this.b = str;
        this.c = x54Var;
        this.d = ebcVar;
        this.e = pdcVar;
    }

    public final void a(xa0 xa0Var, qdc qdcVar) {
        ebc ebcVar = this.d;
        if (ebcVar != null) {
            pdc pdcVar = this.e;
            ze3 ze3Var = pdcVar.c;
            bc0 b = this.a.b(xa0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(pdcVar.a.d());
            obj.g = Long.valueOf(pdcVar.b.d());
            obj.a = this.b;
            obj.e = new t54(this.c, (byte[]) ebcVar.apply(xa0Var.b));
            obj.c = xa0Var.a;
            rb0 rb0Var = xa0Var.d;
            if (rb0Var != null) {
                obj.d = rb0Var.a;
            }
            ze3Var.b.execute(new lp1(ze3Var, b, qdcVar, obj.b(), (byte) 12));
            return;
        }
        t8d.i("Null transformer");
    }
}
