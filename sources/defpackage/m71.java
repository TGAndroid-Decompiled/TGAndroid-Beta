package defpackage;
public final class m71 implements v36 {
    public final byte a;
    public final p71 b;
    public final g71 c;

    public m71(p71 p71Var, g71 g71Var, byte b) {
        this.a = b;
        this.b = p71Var;
        this.c = g71Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        g71 g71Var = this.c;
        p71 p71Var = this.b;
        switch (b) {
            case 0:
                g71Var.b = i;
                p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
                bm.Y3(p71Var.b);
                return;
            default:
                if (i == 4) {
                    p71Var.d.remove(g71Var);
                    p71Var.a0();
                } else {
                    g71Var.b = i;
                    bm.Y3(p71Var.b);
                }
                p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
                return;
        }
    }
}
