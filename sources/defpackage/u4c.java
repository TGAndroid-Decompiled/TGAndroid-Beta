package defpackage;
public enum u4c extends e7c {
    public u4c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.d(false);
            o4cVar.c = e7c.F;
            return;
        }
        o4cVar.h("</");
        o4cVar.c = e7c.e;
    }
}
