package defpackage;
public final class tb5 implements Runnable {
    public final byte a;
    public final r54 b;
    public final int c;

    public tb5(r54 r54Var, int i, byte b) {
        this.a = b;
        this.b = r54Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r54 r54Var = this.b;
        switch (b) {
            case 0:
                t97 t97Var = ((vb5) ((b73) r54Var.f).d).d;
                if (t97Var != null) {
                    t97Var.j(i);
                    return;
                }
                return;
            default:
                t97 t97Var2 = ((vb5) ((b73) r54Var.f).d).d;
                if (t97Var2 != null) {
                    t97Var2.k(i);
                    return;
                }
                return;
        }
    }
}
