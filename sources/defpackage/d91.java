package defpackage;
public final class d91 implements ma6 {
    public final byte a;
    public final g91 b;
    public final x81 c;

    public d91(g91 g91Var, x81 x81Var, byte b) {
        this.a = b;
        this.b = g91Var;
        this.c = x81Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        x81 x81Var = this.c;
        g91 g91Var = this.b;
        switch (b) {
            case 0:
                x81Var.b = i;
                g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
                cn.Z3(g91Var.b);
                return;
            default:
                if (i == 4) {
                    g91Var.d.remove(x81Var);
                    g91Var.g0();
                } else {
                    x81Var.b = i;
                    cn.Z3(g91Var.b);
                }
                g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
                return;
        }
    }
}
