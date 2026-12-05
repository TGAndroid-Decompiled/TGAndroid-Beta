package defpackage;
public enum d2c extends f4c {
    public d2c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
            return;
        }
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    p1cVar.h(jl1Var.g('-', '<', 0));
                    return;
                } else {
                    p1cVar.a(f4c.O);
                    return;
                }
            }
            p1cVar.f('-');
            p1cVar.a(f4c.M);
            return;
        }
        p1cVar.m(this);
        jl1Var.a();
        p1cVar.f((char) 65533);
    }
}
