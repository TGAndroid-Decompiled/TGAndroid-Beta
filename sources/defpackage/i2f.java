package defpackage;
public enum i2f extends s3f {
    public i2f() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String g = fl1Var.g(s3f.I0);
        int length = g.length();
        x0f x0fVar = c1fVar.i;
        if (length > 0) {
            x0fVar.w(g);
        } else {
            x0fVar.j = true;
        }
        char d = fl1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        c1fVar.i.v(d);
                        return;
                    } else {
                        c1fVar.c = s3f.h0;
                        return;
                    }
                }
                int[] c = c1fVar.c('\'', true);
                x0f x0fVar2 = c1fVar.i;
                if (c != null) {
                    x0fVar2.x(c);
                    return;
                } else {
                    x0fVar2.v('&');
                    return;
                }
            }
            c1fVar.l(this);
            c1fVar.c = s3f.a;
            return;
        }
        c1fVar.m(this);
        c1fVar.i.v((char) 65533);
    }
}
