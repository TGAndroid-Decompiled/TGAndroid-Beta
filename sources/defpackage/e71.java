package defpackage;
public final class e71 implements w16 {
    public final byte a;
    public final h71 b;
    public final y61 c;

    public e71(h71 h71Var, y61 y61Var, byte b) {
        this.a = b;
        this.b = h71Var;
        this.c = y61Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        y61 y61Var = this.c;
        h71 h71Var = this.b;
        switch (b) {
            case 0:
                y61Var.b = i;
                h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
                ul.X3(h71Var.b);
                return;
            default:
                if (i == 4) {
                    h71Var.d.remove(y61Var);
                    h71Var.Z();
                } else {
                    y61Var.b = i;
                    ul.X3(h71Var.b);
                }
                h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
                return;
        }
    }
}
