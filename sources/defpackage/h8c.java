package defpackage;

import java.util.HashMap;
public final class h8c {
    public final tb0 a;
    public final String b;
    public final s44 c;
    public final z5c d;
    public final i8c e;

    public h8c(tb0 tb0Var, String str, s44 s44Var, z5c z5cVar, i8c i8cVar) {
        this.a = tb0Var;
        this.b = str;
        this.c = s44Var;
        this.d = z5cVar;
        this.e = i8cVar;
    }

    public final void a(pa0 pa0Var, j8c j8cVar) {
        z5c z5cVar = this.d;
        if (z5cVar != null) {
            i8c i8cVar = this.e;
            zd3 zd3Var = i8cVar.c;
            tb0 b = this.a.b(pa0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(i8cVar.a.e());
            obj.g = Long.valueOf(i8cVar.b.e());
            obj.a = this.b;
            obj.e = new o44(this.c, (byte[]) z5cVar.apply(pa0Var.b));
            obj.c = pa0Var.a;
            jb0 jb0Var = pa0Var.d;
            if (jb0Var != null) {
                obj.d = jb0Var.a;
            }
            zd3Var.b.execute(new bp1(zd3Var, b, j8cVar, obj.b(), (byte) 12));
            return;
        }
        w3d.j("Null transformer");
    }
}
