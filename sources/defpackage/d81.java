package defpackage;
public final class d81 implements e96 {
    public final byte a;
    public final g81 b;
    public final x71 c;

    public d81(g81 g81Var, x71 x71Var, byte b) {
        this.a = b;
        this.b = g81Var;
        this.c = x71Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        x71 x71Var = this.c;
        g81 g81Var = this.b;
        switch (b) {
            case 0:
                x71Var.b = i;
                g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
                cm.Y3(g81Var.b);
                return;
            default:
                if (i == 4) {
                    g81Var.d.remove(x71Var);
                    g81Var.g0();
                } else {
                    x71Var.b = i;
                    cm.Y3(g81Var.b);
                }
                g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
                return;
        }
    }
}
