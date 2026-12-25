package defpackage;

import java.util.HashMap;
public final class epc {
    public final nd0 a;
    public final String b;
    public final pa4 c;
    public final pmc d;
    public final fpc e;

    public epc(nd0 nd0Var, String str, pa4 pa4Var, pmc pmcVar, fpc fpcVar) {
        this.a = nd0Var;
        this.b = str;
        this.c = pa4Var;
        this.d = pmcVar;
        this.e = fpcVar;
    }

    public final void a(jc0 jc0Var, gpc gpcVar) {
        pmc pmcVar = this.d;
        if (pmcVar != null) {
            fpc fpcVar = this.e;
            li3 li3Var = fpcVar.c;
            nd0 b = this.a.b(jc0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(fpcVar.a.u());
            obj.g = Long.valueOf(fpcVar.b.u());
            obj.a = this.b;
            obj.e = new ia4(this.c, (byte[]) pmcVar.apply(jc0Var.b));
            obj.c = jc0Var.a;
            dd0 dd0Var = jc0Var.d;
            if (dd0Var != null) {
                obj.d = dd0Var.a;
            }
            li3Var.b.execute(new br1(li3Var, b, gpcVar, obj.b(), (byte) 12));
            return;
        }
        pod.j("Null transformer");
    }
}
