package defpackage;

import java.util.HashMap;
public final class gac {
    public final db0 a;
    public final String b;
    public final v44 c;
    public final y7c d;
    public final hac e;

    public gac(db0 db0Var, String str, v44 v44Var, y7c y7cVar, hac hacVar) {
        this.a = db0Var;
        this.b = str;
        this.c = v44Var;
        this.d = y7cVar;
        this.e = hacVar;
    }

    public final void a(z90 z90Var, iac iacVar) {
        y7c y7cVar = this.d;
        if (y7cVar != null) {
            hac hacVar = this.e;
            xd3 xd3Var = hacVar.c;
            db0 b = this.a.b(z90Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(hacVar.a.e());
            obj.g = Long.valueOf(hacVar.b.e());
            obj.a = this.b;
            obj.e = new r44(this.c, (byte[]) y7cVar.apply(z90Var.b));
            obj.c = z90Var.a;
            ta0 ta0Var = z90Var.d;
            if (ta0Var != null) {
                obj.d = ta0Var.a;
            }
            xd3Var.b.execute(new po1(xd3Var, b, iacVar, obj.b(), (byte) 12));
            return;
        }
        p5d.j("Null transformer");
    }
}
