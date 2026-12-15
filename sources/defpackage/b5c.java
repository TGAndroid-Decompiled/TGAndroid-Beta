package defpackage;
public enum b5c extends e7c {
    public b5c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.m('-')) {
            o4cVar.f('-');
            o4cVar.a(e7c.N);
            return;
        }
        o4cVar.c = e7c.f;
    }
}
