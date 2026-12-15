package defpackage;
public enum v4c extends t6c {
    public v4c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            d4cVar.d(false);
            x3c x3cVar = d4cVar.i;
            char i = ul1Var.i();
            x3cVar.getClass();
            x3cVar.y(String.valueOf(i));
            d4cVar.h.append(ul1Var.i());
            d4cVar.a(t6c.Q);
            return;
        }
        d4cVar.h("</");
        d4cVar.c = t6c.L;
    }
}
