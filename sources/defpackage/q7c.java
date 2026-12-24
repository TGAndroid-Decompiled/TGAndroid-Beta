package defpackage;
public enum q7c extends t9c {
    public q7c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.m('-')) {
            d7cVar.f('-');
            d7cVar.a(t9c.N);
            return;
        }
        d7cVar.c = t9c.f;
    }
}
