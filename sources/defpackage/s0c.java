package defpackage;
public enum s0c extends q2c {
    public s0c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.d(false);
            vzb vzbVar = a0cVar.i;
            char i = jl1Var.i();
            vzbVar.getClass();
            vzbVar.y(String.valueOf(i));
            a0cVar.h.append(jl1Var.i());
            a0cVar.a(q2c.Q);
            return;
        }
        a0cVar.h("</");
        a0cVar.c = q2c.L;
    }
}
