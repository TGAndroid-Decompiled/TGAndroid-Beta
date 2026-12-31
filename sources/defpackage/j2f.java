package defpackage;
public enum j2f extends s3f {
    public j2f() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char i = fl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        c1fVar.h(fl1Var.g('&', '<', 0));
                        return;
                    } else {
                        c1fVar.g(new u0f());
                        return;
                    }
                }
                c1fVar.a(s3f.s);
                return;
            }
            c1fVar.a(s3f.d);
            return;
        }
        c1fVar.m(this);
        fl1Var.a();
        c1fVar.f((char) 65533);
    }
}
