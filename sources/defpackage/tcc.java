package defpackage;

import java.util.HashMap;
public final class tcc {
    public final rb0 a;
    public final String b;
    public final r54 c;
    public final kac d;
    public final vcc e;

    public tcc(rb0 rb0Var, String str, r54 r54Var, kac kacVar, vcc vccVar) {
        this.a = rb0Var;
        this.b = str;
        this.c = r54Var;
        this.d = kacVar;
        this.e = vccVar;
    }

    public final void a(na0 na0Var, wcc wccVar) {
        kac kacVar = this.d;
        if (kacVar != null) {
            vcc vccVar = this.e;
            qe3 qe3Var = vccVar.c;
            rb0 b = this.a.b(na0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(vccVar.a.e());
            obj.g = Long.valueOf(vccVar.b.e());
            obj.a = this.b;
            obj.e = new n54(this.c, (byte[]) kacVar.apply(na0Var.b));
            obj.c = na0Var.a;
            hb0 hb0Var = na0Var.d;
            if (hb0Var != null) {
                obj.d = hb0Var.a;
            }
            qe3Var.b.execute(new dp1(qe3Var, b, wccVar, obj.b(), (byte) 12));
            return;
        }
        b8d.i("Null transformer");
    }
}
