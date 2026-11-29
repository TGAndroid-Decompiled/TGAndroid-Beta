package defpackage;
public final class a71 implements hz5 {
    public final byte a;
    public final d71 b;
    public final u61 c;

    public a71(d71 d71Var, u61 u61Var, byte b) {
        this.a = b;
        this.b = d71Var;
        this.c = u61Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        u61 u61Var = this.c;
        d71 d71Var = this.b;
        switch (b) {
            case 0:
                u61Var.b = i;
                d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
                hm.V3(d71Var.b);
                return;
            default:
                if (i == 4) {
                    d71Var.d.remove(u61Var);
                    d71Var.Z();
                } else {
                    u61Var.b = i;
                    hm.V3(d71Var.b);
                }
                d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
                return;
        }
    }
}
