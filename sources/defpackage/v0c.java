package defpackage;
public enum v0c extends q2c {
    public v0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char i = kl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        a0cVar.h(kl1Var.g('-', '<', 0));
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.c = q2c.a;
                    return;
                }
                a0cVar.f(i);
                a0cVar.a(q2c.V);
                return;
            }
            a0cVar.f(i);
            a0cVar.a(q2c.T);
            return;
        }
        a0cVar.m(this);
        kl1Var.a();
        a0cVar.f((char) 65533);
    }
}
