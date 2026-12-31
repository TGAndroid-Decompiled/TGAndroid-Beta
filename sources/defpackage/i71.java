package defpackage;
public final class i71 implements x06 {
    public final byte a;
    public final k71 b;
    public final c71 c;

    public i71(k71 k71Var, c71 c71Var, byte b) {
        this.a = b;
        this.b = k71Var;
        this.c = c71Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        c71 c71Var = this.c;
        k71 k71Var = this.b;
        switch (b) {
            case 0:
                c71Var.b = i;
                k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
                pm.a4(k71Var.b);
                return;
            default:
                if (i == 4) {
                    k71Var.d.remove(c71Var);
                    k71Var.e0();
                } else {
                    c71Var.b = i;
                    pm.a4(k71Var.b);
                }
                k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
                return;
        }
    }
}
