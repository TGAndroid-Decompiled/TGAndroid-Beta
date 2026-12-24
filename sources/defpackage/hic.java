package defpackage;

import java.util.HashMap;
public final class hic {
    public final cc0 a;
    public final String b;
    public final m64 c;
    public final xfc d;
    public final iic e;

    public hic(cc0 cc0Var, String str, m64 m64Var, xfc xfcVar, iic iicVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = m64Var;
        this.d = xfcVar;
        this.e = iicVar;
    }

    public final void a(ya0 ya0Var, jic jicVar) {
        xfc xfcVar = this.d;
        if (xfcVar != null) {
            iic iicVar = this.e;
            jf3 jf3Var = iicVar.c;
            cc0 b = this.a.b(ya0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(iicVar.a.d());
            obj.g = Long.valueOf(iicVar.b.d());
            obj.a = this.b;
            obj.e = new i64(this.c, (byte[]) xfcVar.apply(ya0Var.b));
            obj.c = ya0Var.a;
            sb0 sb0Var = ya0Var.d;
            if (sb0Var != null) {
                obj.d = sb0Var.a;
            }
            jf3Var.b.execute(new hp1(jf3Var, b, jicVar, obj.b(), (byte) 12));
            return;
        }
        hed.f("Null transformer");
    }
}
