package defpackage;
public enum c5c extends a7c {
    public c5c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.d(false);
            e4c e4cVar = k4cVar.i;
            char i = ul1Var.i();
            e4cVar.getClass();
            e4cVar.y(String.valueOf(i));
            k4cVar.h.append(ul1Var.i());
            k4cVar.a(a7c.Q);
            return;
        }
        k4cVar.h("</");
        k4cVar.c = a7c.L;
    }
}
