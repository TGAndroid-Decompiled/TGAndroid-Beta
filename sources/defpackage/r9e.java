package defpackage;

import java.util.HashMap;
public final class r9e {
    public final ld0 a;
    public final String b;
    public final la4 c;
    public final b7e d;
    public final s9e e;

    public r9e(ld0 ld0Var, String str, la4 la4Var, b7e b7eVar, s9e s9eVar) {
        this.a = ld0Var;
        this.b = str;
        this.c = la4Var;
        this.d = b7eVar;
        this.e = s9eVar;
    }

    public final void a(hc0 hc0Var, t9e t9eVar) {
        b7e b7eVar = this.d;
        if (b7eVar != null) {
            s9e s9eVar = this.e;
            ei3 ei3Var = s9eVar.c;
            ld0 b = this.a.b(hc0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(s9eVar.a.t());
            obj.g = Long.valueOf(s9eVar.b.t());
            obj.a = this.b;
            obj.e = new ea4(this.c, (byte[]) b7eVar.apply(hc0Var.b));
            obj.c = hc0Var.a;
            bd0 bd0Var = hc0Var.d;
            if (bd0Var != null) {
                obj.d = bd0Var.a;
            }
            ei3Var.b.execute(new xq1(ei3Var, b, t9eVar, obj.b(), (byte) 12));
            return;
        }
        yaf.i("Null transformer");
    }
}
