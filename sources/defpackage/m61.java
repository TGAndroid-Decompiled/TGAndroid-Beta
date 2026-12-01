package defpackage;
public final class m61 implements n06 {
    public final byte a;
    public final p61 b;
    public final g61 c;

    public m61(p61 p61Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = p61Var;
        this.c = g61Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        g61 g61Var = this.c;
        p61 p61Var = this.b;
        switch (b) {
            case 0:
                g61Var.b = i;
                p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
                gl.W3(p61Var.b);
                return;
            default:
                if (i == 4) {
                    p61Var.d.remove(g61Var);
                    p61Var.Y();
                } else {
                    g61Var.b = i;
                    gl.W3(p61Var.b);
                }
                p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
                return;
        }
    }
}
