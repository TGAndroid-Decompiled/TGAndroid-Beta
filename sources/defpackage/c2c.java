package defpackage;
public enum c2c extends f4c {
    public c2c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.m('-')) {
            p1cVar.f('-');
            p1cVar.a(f4c.N);
            return;
        }
        p1cVar.c = f4c.f;
    }
}
