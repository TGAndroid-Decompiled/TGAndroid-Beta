package defpackage;
public final class b91 implements ja6 {
    public final byte a;
    public final e91 b;
    public final v81 c;

    public b91(e91 e91Var, v81 v81Var, byte b) {
        this.a = b;
        this.b = e91Var;
        this.c = v81Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        v81 v81Var = this.c;
        e91 e91Var = this.b;
        switch (b) {
            case 0:
                v81Var.b = i;
                e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
                cn.Z3(e91Var.b);
                return;
            default:
                if (i == 4) {
                    e91Var.d.remove(v81Var);
                    e91Var.g0();
                } else {
                    v81Var.b = i;
                    cn.Z3(e91Var.b);
                }
                e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
                return;
        }
    }
}
