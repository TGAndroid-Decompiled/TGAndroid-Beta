package defpackage;
public enum q5c extends a7c {
    public q5c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String g = ul1Var.g(a7c.F0);
        int length = g.length();
        e4c e4cVar = k4cVar.i;
        if (length > 0) {
            e4cVar.w(g);
        } else {
            e4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        k4cVar.i.v(d);
                        return;
                    } else {
                        k4cVar.c = a7c.e0;
                        return;
                    }
                }
                int[] c = k4cVar.c('\'', true);
                e4c e4cVar2 = k4cVar.i;
                if (c != null) {
                    e4cVar2.x(c);
                    return;
                } else {
                    e4cVar2.v('&');
                    return;
                }
            }
            k4cVar.l(this);
            k4cVar.c = a7c.a;
            return;
        }
        k4cVar.m(this);
        k4cVar.i.v((char) 65533);
    }
}
