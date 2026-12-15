package defpackage;
public enum l5c extends e7c {
    public l5c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        j5c j5cVar = e7c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        o4cVar.f(d);
                        o4cVar.c = j5cVar;
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.c = e7c.a;
                    return;
                }
                o4cVar.f(d);
                o4cVar.c = e7c.V;
                return;
            }
            o4cVar.f(d);
            o4cVar.c = e7c.U;
            return;
        }
        o4cVar.m(this);
        o4cVar.f((char) 65533);
        o4cVar.c = j5cVar;
    }
}
