package defpackage;
public final class t95 implements Runnable {
    public final byte a;
    public final u95 b;

    public t95(u95 u95Var, byte b) {
        this.a = b;
        this.b = u95Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u95 u95Var = this.b;
        switch (b) {
            case 0:
                sb sbVar = u95Var.b;
                if (sbVar != null) {
                    sbVar.setVisibility(0);
                }
                gl.e3(new t95(u95Var, (byte) 2), 16L);
                return;
            case 1:
                sb sbVar2 = u95Var.b;
                if (sbVar2 != null) {
                    sbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                u95Var.b();
                return;
        }
    }
}
