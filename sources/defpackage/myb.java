package defpackage;
public enum myb extends p0c {
    public myb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.m('-')) {
            zxbVar.f('-');
            zxbVar.a(p0c.N);
            return;
        }
        zxbVar.c = p0c.f;
    }
}
