package defpackage;

import java.util.HashMap;
public final class nqc {
    public final nd0 a;
    public final String b;
    public final ra4 c;
    public final xnc d;
    public final oqc e;

    public nqc(nd0 nd0Var, String str, ra4 ra4Var, xnc xncVar, oqc oqcVar) {
        this.a = nd0Var;
        this.b = str;
        this.c = ra4Var;
        this.d = xncVar;
        this.e = oqcVar;
    }

    public final void a(jc0 jc0Var, pqc pqcVar) {
        xnc xncVar = this.d;
        if (xncVar != null) {
            oqc oqcVar = this.e;
            ni3 ni3Var = oqcVar.c;
            nd0 b = this.a.b(jc0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(oqcVar.a.u());
            obj.g = Long.valueOf(oqcVar.b.u());
            obj.a = this.b;
            obj.e = new ka4(this.c, (byte[]) xncVar.apply(jc0Var.b));
            obj.c = jc0Var.a;
            dd0 dd0Var = jc0Var.d;
            if (dd0Var != null) {
                obj.d = dd0Var.a;
            }
            ni3Var.b.execute(new dr1(ni3Var, b, pqcVar, obj.b(), (byte) 12));
            return;
        }
        uod.j("Null transformer");
    }
}
