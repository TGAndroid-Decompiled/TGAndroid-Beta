package defpackage;

import java.util.HashMap;
public final class hoc {
    public final nc0 a;
    public final String b;
    public final k94 c;
    public final tlc d;
    public final ioc e;

    public hoc(nc0 nc0Var, String str, k94 k94Var, tlc tlcVar, ioc iocVar) {
        this.a = nc0Var;
        this.b = str;
        this.c = k94Var;
        this.d = tlcVar;
        this.e = iocVar;
    }

    public final void a(jb0 jb0Var, joc jocVar) {
        tlc tlcVar = this.d;
        if (tlcVar != null) {
            ioc iocVar = this.e;
            jh3 jh3Var = iocVar.c;
            nc0 b = this.a.b(jb0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(iocVar.a.u());
            obj.g = Long.valueOf(iocVar.b.u());
            obj.a = this.b;
            obj.e = new d94(this.c, (byte[]) tlcVar.apply(jb0Var.b));
            obj.c = jb0Var.a;
            dc0 dc0Var = jb0Var.d;
            if (dc0Var != null) {
                obj.d = dc0Var.a;
            }
            jh3Var.b.execute(new eq1(jh3Var, b, jocVar, obj.b(), (byte) 12));
            return;
        }
        ild.c("Null transformer");
    }
}
