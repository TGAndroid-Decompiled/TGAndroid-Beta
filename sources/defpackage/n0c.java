package defpackage;
public enum n0c extends q2c {
    public n0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.m('-')) {
            a0cVar.f('-');
            a0cVar.a(q2c.N);
            return;
        }
        a0cVar.c = q2c.f;
    }
}
