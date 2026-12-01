package defpackage;
public enum c0c extends v1c {
    public c0c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        a0c a0cVar = v1c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        fzbVar.f(d);
                        fzbVar.c = a0cVar;
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.c = v1c.a;
                    return;
                }
                fzbVar.f(d);
                fzbVar.c = v1c.V;
                return;
            }
            fzbVar.f(d);
            fzbVar.c = v1c.U;
            return;
        }
        fzbVar.m(this);
        fzbVar.f((char) 65533);
        fzbVar.c = a0cVar;
    }
}
