package defpackage;
public final class fd5 implements Runnable {
    public final byte a;
    public final gd5 b;

    public fd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                vb vbVar = gd5Var.b;
                if (vbVar != null) {
                    vbVar.setVisibility(0);
                }
                ul.f3(new fd5(gd5Var, (byte) 2), 16L);
                return;
            case 1:
                vb vbVar2 = gd5Var.b;
                if (vbVar2 != null) {
                    vbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                gd5Var.b();
                return;
        }
    }
}
