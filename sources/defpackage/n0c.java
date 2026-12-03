package defpackage;
public enum n0c extends q2c {
    public n0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.m('-')) {
            a0cVar.f('-');
            a0cVar.a(q2c.N);
            return;
        }
        a0cVar.c = q2c.f;
    }
}
