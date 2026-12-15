package defpackage;

import java.util.HashMap;
public final class qfc {
    public final cc0 a;
    public final String b;
    public final o64 c;
    public final gdc d;
    public final rfc e;

    public qfc(cc0 cc0Var, String str, o64 o64Var, gdc gdcVar, rfc rfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = o64Var;
        this.d = gdcVar;
        this.e = rfcVar;
    }

    public final void a(ya0 ya0Var, sfc sfcVar) {
        gdc gdcVar = this.d;
        if (gdcVar != null) {
            rfc rfcVar = this.e;
            nf3 nf3Var = rfcVar.c;
            cc0 b = this.a.b(ya0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(rfcVar.a.c());
            obj.g = Long.valueOf(rfcVar.b.c());
            obj.a = this.b;
            obj.e = new k64(this.c, (byte[]) gdcVar.apply(ya0Var.b));
            obj.c = ya0Var.a;
            sb0 sb0Var = ya0Var.d;
            if (sb0Var != null) {
                obj.d = sb0Var.a;
            }
            nf3Var.b.execute(new kp1(nf3Var, b, sfcVar, obj.b(), (byte) 12));
            return;
        }
        zad.f("Null transformer");
    }
}
