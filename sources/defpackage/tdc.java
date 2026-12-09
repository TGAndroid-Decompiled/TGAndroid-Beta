package defpackage;

import java.util.HashMap;
public final class tdc {
    public final bc0 a;
    public final String b;
    public final z54 c;
    public final kbc d;
    public final udc e;

    public tdc(bc0 bc0Var, String str, z54 z54Var, kbc kbcVar, udc udcVar) {
        this.a = bc0Var;
        this.b = str;
        this.c = z54Var;
        this.d = kbcVar;
        this.e = udcVar;
    }

    public final void a(xa0 xa0Var, vdc vdcVar) {
        kbc kbcVar = this.d;
        if (kbcVar != null) {
            udc udcVar = this.e;
            bf3 bf3Var = udcVar.c;
            bc0 b = this.a.b(xa0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(udcVar.a.d());
            obj.g = Long.valueOf(udcVar.b.d());
            obj.a = this.b;
            obj.e = new v54(this.c, (byte[]) kbcVar.apply(xa0Var.b));
            obj.c = xa0Var.a;
            rb0 rb0Var = xa0Var.d;
            if (rb0Var != null) {
                obj.d = rb0Var.a;
            }
            bf3Var.b.execute(new np1(bf3Var, b, vdcVar, obj.b(), (byte) 12));
            return;
        }
        c9d.i("Null transformer");
    }
}
