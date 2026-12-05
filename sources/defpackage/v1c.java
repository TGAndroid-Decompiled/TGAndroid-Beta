package defpackage;
public enum v1c extends f4c {
    public v1c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            p1cVar.d(false);
            p1cVar.c = f4c.F;
            return;
        }
        p1cVar.h("</");
        p1cVar.c = f4c.e;
    }
}
