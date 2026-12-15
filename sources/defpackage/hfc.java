package defpackage;

import java.util.HashMap;
public final class hfc {
    public final cc0 a;
    public final String b;
    public final l64 c;
    public final xcc d;
    public final ifc e;

    public hfc(cc0 cc0Var, String str, l64 l64Var, xcc xccVar, ifc ifcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = l64Var;
        this.d = xccVar;
        this.e = ifcVar;
    }

    public final void a(ya0 ya0Var, jfc jfcVar) {
        xcc xccVar = this.d;
        if (xccVar != null) {
            ifc ifcVar = this.e;
            nf3 nf3Var = ifcVar.c;
            cc0 b = this.a.b(ya0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(ifcVar.a.c());
            obj.g = Long.valueOf(ifcVar.b.c());
            obj.a = this.b;
            obj.e = new h64(this.c, (byte[]) xccVar.apply(ya0Var.b));
            obj.c = ya0Var.a;
            sb0 sb0Var = ya0Var.d;
            if (sb0Var != null) {
                obj.d = sb0Var.a;
            }
            nf3Var.b.execute(new kp1(nf3Var, b, jfcVar, obj.b(), (byte) 12));
            return;
        }
        oad.f("Null transformer");
    }
}
