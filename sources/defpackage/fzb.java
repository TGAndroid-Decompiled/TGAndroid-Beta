package defpackage;
public enum fzb extends p0c {
    public fzb() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String g = kk1Var.g(p0c.F0);
        int length = g.length();
        uxb uxbVar = zxbVar.i;
        if (length > 0) {
            uxbVar.w(g);
        } else {
            uxbVar.j = true;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        zxbVar.i.v(d);
                        return;
                    } else {
                        zxbVar.c = p0c.e0;
                        return;
                    }
                }
                int[] c = zxbVar.c('\'', true);
                uxb uxbVar2 = zxbVar.i;
                if (c != null) {
                    uxbVar2.x(c);
                    return;
                } else {
                    uxbVar2.v('&');
                    return;
                }
            }
            zxbVar.l(this);
            zxbVar.c = p0c.a;
            return;
        }
        zxbVar.m(this);
        zxbVar.i.v((char) 65533);
    }
}
