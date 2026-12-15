package defpackage;
public enum u4c extends c7c {
    public u4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '!') {
            if (d != '/') {
                m4cVar.h("<");
                ul1Var.q();
                m4cVar.c = c7c.f;
                return;
            }
            m4cVar.e();
            m4cVar.c = c7c.H;
            return;
        }
        m4cVar.h("<!");
        m4cVar.c = c7c.J;
    }
}
