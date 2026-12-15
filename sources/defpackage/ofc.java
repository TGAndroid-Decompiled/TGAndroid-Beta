package defpackage;

import java.util.HashMap;
public final class ofc {
    public final cc0 a;
    public final String b;
    public final n64 c;
    public final edc d;
    public final pfc e;

    public ofc(cc0 cc0Var, String str, n64 n64Var, edc edcVar, pfc pfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = n64Var;
        this.d = edcVar;
        this.e = pfcVar;
    }

    public final void a(ya0 ya0Var, qfc qfcVar) {
        edc edcVar = this.d;
        if (edcVar != null) {
            pfc pfcVar = this.e;
            nf3 nf3Var = pfcVar.c;
            cc0 b = this.a.b(ya0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(pfcVar.a.c());
            obj.g = Long.valueOf(pfcVar.b.c());
            obj.a = this.b;
            obj.e = new j64(this.c, (byte[]) edcVar.apply(ya0Var.b));
            obj.c = ya0Var.a;
            sb0 sb0Var = ya0Var.d;
            if (sb0Var != null) {
                obj.d = sb0Var.a;
            }
            nf3Var.b.execute(new kp1(nf3Var, b, qfcVar, obj.b(), (byte) 12));
            return;
        }
        xad.f("Null transformer");
    }
}
