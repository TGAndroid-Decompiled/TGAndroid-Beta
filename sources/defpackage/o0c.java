package defpackage;
public enum o0c extends q2c {
    public o0c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    a0cVar.h(jl1Var.g('-', '<', 0));
                    return;
                } else {
                    a0cVar.a(q2c.O);
                    return;
                }
            }
            a0cVar.f('-');
            a0cVar.a(q2c.M);
            return;
        }
        a0cVar.m(this);
        jl1Var.a();
        a0cVar.f((char) 65533);
    }
}
