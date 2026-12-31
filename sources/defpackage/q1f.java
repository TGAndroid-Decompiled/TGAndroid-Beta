package defpackage;
public enum q1f extends s3f {
    public q1f() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.j()) {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
            return;
        }
        char i = fl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    c1fVar.h(fl1Var.g('-', '<', 0));
                    return;
                } else {
                    c1fVar.a(s3f.R);
                    return;
                }
            }
            c1fVar.f('-');
            c1fVar.a(s3f.P);
            return;
        }
        c1fVar.m(this);
        fl1Var.a();
        c1fVar.f((char) 65533);
    }
}
