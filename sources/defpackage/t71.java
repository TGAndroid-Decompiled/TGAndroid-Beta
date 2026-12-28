package defpackage;
public final class t71 implements h46 {
    public final byte a;
    public final v71 b;
    public final n71 c;

    public t71(v71 v71Var, n71 n71Var, byte b) {
        this.a = b;
        this.b = v71Var;
        this.c = n71Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        n71 n71Var = this.c;
        v71 v71Var = this.b;
        switch (b) {
            case 0:
                n71Var.b = i;
                v71Var.getMessagesController().n4.h(v71Var.e, v71Var.d);
                nm.a4(v71Var.b);
                return;
            default:
                if (i == 4) {
                    v71Var.d.remove(n71Var);
                    v71Var.h0();
                } else {
                    n71Var.b = i;
                    nm.a4(v71Var.b);
                }
                v71Var.getMessagesController().n4.h(v71Var.e, v71Var.d);
                return;
        }
    }
}
