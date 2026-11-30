package defpackage;
public final class b61 implements my5 {
    public final byte a;
    public final e61 b;
    public final v51 c;

    public b61(e61 e61Var, v51 v51Var, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = v51Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        v51 v51Var = this.c;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                v51Var.b = i;
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                gl.W3(e61Var.b);
                return;
            default:
                if (i == 4) {
                    e61Var.d.remove(v51Var);
                    e61Var.X();
                } else {
                    v51Var.b = i;
                    gl.W3(e61Var.b);
                }
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                return;
        }
    }
}
