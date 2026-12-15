package defpackage;
public enum j5c extends e7c {
    public j5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        o4cVar.h(ul1Var.g('-', '<', 0));
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.c = e7c.a;
                    return;
                }
                o4cVar.f(i);
                o4cVar.a(e7c.V);
                return;
            }
            o4cVar.f(i);
            o4cVar.a(e7c.T);
            return;
        }
        o4cVar.m(this);
        ul1Var.a();
        o4cVar.f((char) 65533);
    }
}
