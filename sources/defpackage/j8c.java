package defpackage;
public enum j8c extends t9c {
    public j8c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String g = rl1Var.g(t9c.F0);
        int length = g.length();
        y6c y6cVar = d7cVar.i;
        if (length > 0) {
            y6cVar.w(g);
        } else {
            y6cVar.j = true;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        d7cVar.i.v(d);
                        return;
                    } else {
                        d7cVar.c = t9c.e0;
                        return;
                    }
                }
                int[] c = d7cVar.c('\'', true);
                y6c y6cVar2 = d7cVar.i;
                if (c != null) {
                    y6cVar2.x(c);
                    return;
                } else {
                    y6cVar2.v('&');
                    return;
                }
            }
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        d7cVar.m(this);
        d7cVar.i.v((char) 65533);
    }
}
