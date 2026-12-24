package defpackage;
public enum p7c extends t9c {
    public p7c() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.m('-')) {
            d7cVar.f('-');
            d7cVar.a(t9c.K);
            return;
        }
        d7cVar.c = t9c.f;
    }
}
