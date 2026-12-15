package defpackage;
public enum c5c extends e7c {
    public c5c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            o4cVar.l(this);
            o4cVar.c = e7c.a;
            return;
        }
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    o4cVar.h(ul1Var.g('-', '<', 0));
                    return;
                } else {
                    o4cVar.a(e7c.O);
                    return;
                }
            }
            o4cVar.f('-');
            o4cVar.a(e7c.M);
            return;
        }
        o4cVar.m(this);
        ul1Var.a();
        o4cVar.f((char) 65533);
    }
}
