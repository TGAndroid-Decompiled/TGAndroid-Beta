package defpackage;
public enum f5c extends a7c {
    public f5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        k4cVar.h(ul1Var.g('-', '<', 0));
                        return;
                    }
                    k4cVar.l(this);
                    k4cVar.c = a7c.a;
                    return;
                }
                k4cVar.f(i);
                k4cVar.a(a7c.V);
                return;
            }
            k4cVar.f(i);
            k4cVar.a(a7c.T);
            return;
        }
        k4cVar.m(this);
        ul1Var.a();
        k4cVar.f((char) 65533);
    }
}
