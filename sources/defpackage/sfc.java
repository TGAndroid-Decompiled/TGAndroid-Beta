package defpackage;

import java.util.HashMap;
public final class sfc {
    public final cc0 a;
    public final String b;
    public final o64 c;
    public final idc d;
    public final tfc e;

    public sfc(cc0 cc0Var, String str, o64 o64Var, idc idcVar, tfc tfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = o64Var;
        this.d = idcVar;
        this.e = tfcVar;
    }

    public final void a(ya0 ya0Var, ufc ufcVar) {
        idc idcVar = this.d;
        if (idcVar != null) {
            tfc tfcVar = this.e;
            nf3 nf3Var = tfcVar.c;
            cc0 b = this.a.b(ya0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(tfcVar.a.c());
            obj.g = Long.valueOf(tfcVar.b.c());
            obj.a = this.b;
            obj.e = new k64(this.c, (byte[]) idcVar.apply(ya0Var.b));
            obj.c = ya0Var.a;
            sb0 sb0Var = ya0Var.d;
            if (sb0Var != null) {
                obj.d = sb0Var.a;
            }
            nf3Var.b.execute(new kp1(nf3Var, b, ufcVar, obj.b(), (byte) 12));
            return;
        }
        bbd.f("Null transformer");
    }
}
