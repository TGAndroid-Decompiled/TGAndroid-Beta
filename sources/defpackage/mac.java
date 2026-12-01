package defpackage;

import java.util.HashMap;
public final class mac {
    public final db0 a;
    public final String b;
    public final v44 c;
    public final d8c d;
    public final nac e;

    public mac(db0 db0Var, String str, v44 v44Var, d8c d8cVar, nac nacVar) {
        this.a = db0Var;
        this.b = str;
        this.c = v44Var;
        this.d = d8cVar;
        this.e = nacVar;
    }

    public final void a(z90 z90Var, oac oacVar) {
        d8c d8cVar = this.d;
        if (d8cVar != null) {
            nac nacVar = this.e;
            xd3 xd3Var = nacVar.c;
            db0 b = this.a.b(z90Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(nacVar.a.e());
            obj.g = Long.valueOf(nacVar.b.e());
            obj.a = this.b;
            obj.e = new r44(this.c, (byte[]) d8cVar.apply(z90Var.b));
            obj.c = z90Var.a;
            ta0 ta0Var = z90Var.d;
            if (ta0Var != null) {
                obj.d = ta0Var.a;
            }
            xd3Var.b.execute(new po1(xd3Var, b, oacVar, obj.b(), (byte) 12));
            return;
        }
        u5d.j("Null transformer");
    }
}
