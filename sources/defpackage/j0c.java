package defpackage;
public enum j0c extends q2c {
    public j0c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.I;
            return;
        }
        a0cVar.h("</");
        a0cVar.c = q2c.f;
    }
}
