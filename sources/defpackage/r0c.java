package defpackage;
public enum r0c extends s1c {
    public r0c() {
        super("Comment", 46);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        syb sybVar = czbVar.n;
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    sybVar.e.append(wk1Var.g('-', 0));
                    return;
                }
                czbVar.l(this);
                czbVar.i();
                czbVar.c = s1c.a;
                return;
            }
            czbVar.a(s1c.l0);
            return;
        }
        czbVar.m(this);
        wk1Var.a();
        sybVar.e.append((char) 65533);
    }
}
