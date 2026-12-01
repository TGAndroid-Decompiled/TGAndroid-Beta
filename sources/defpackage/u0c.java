package defpackage;
public enum u0c extends v1c {
    public u0c() {
        super("Comment", 46);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    vybVar.e.append(wk1Var.g('-', 0));
                    return;
                }
                fzbVar.l(this);
                fzbVar.i();
                fzbVar.c = v1c.a;
                return;
            }
            fzbVar.a(v1c.l0);
            return;
        }
        fzbVar.m(this);
        wk1Var.a();
        vybVar.e.append((char) 65533);
    }
}
