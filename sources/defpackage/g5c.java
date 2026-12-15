package defpackage;
public enum g5c extends e7c {
    public g5c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.d(false);
            i4c i4cVar = o4cVar.i;
            char i = ul1Var.i();
            i4cVar.getClass();
            i4cVar.y(String.valueOf(i));
            o4cVar.h.append(ul1Var.i());
            o4cVar.a(e7c.Q);
            return;
        }
        o4cVar.h("</");
        o4cVar.c = e7c.L;
    }
}
