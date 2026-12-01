package defpackage;

import java.util.HashMap;
public final class jac {
    public final db0 a;
    public final String b;
    public final w44 c;
    public final b8c d;
    public final kac e;

    public jac(db0 db0Var, String str, w44 w44Var, b8c b8cVar, kac kacVar) {
        this.a = db0Var;
        this.b = str;
        this.c = w44Var;
        this.d = b8cVar;
        this.e = kacVar;
    }

    public final void a(z90 z90Var, lac lacVar) {
        b8c b8cVar = this.d;
        if (b8cVar != null) {
            kac kacVar = this.e;
            xd3 xd3Var = kacVar.c;
            db0 b = this.a.b(z90Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(kacVar.a.e());
            obj.g = Long.valueOf(kacVar.b.e());
            obj.a = this.b;
            obj.e = new s44(this.c, (byte[]) b8cVar.apply(z90Var.b));
            obj.c = z90Var.a;
            ta0 ta0Var = z90Var.d;
            if (ta0Var != null) {
                obj.d = ta0Var.a;
            }
            xd3Var.b.execute(new po1(xd3Var, b, lacVar, obj.b(), (byte) 12));
            return;
        }
        s5d.j("Null transformer");
    }
}
