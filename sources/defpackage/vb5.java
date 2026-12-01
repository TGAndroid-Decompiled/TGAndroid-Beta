package defpackage;
public final class vb5 implements Runnable {
    public final byte a;
    public final wb5 b;

    public vb5(wb5 wb5Var, byte b) {
        this.a = b;
        this.b = wb5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb5 wb5Var = this.b;
        switch (b) {
            case 0:
                sb sbVar = wb5Var.b;
                if (sbVar != null) {
                    sbVar.setVisibility(0);
                }
                gl.e3(new vb5(wb5Var, (byte) 2), 16L);
                return;
            case 1:
                sb sbVar2 = wb5Var.b;
                if (sbVar2 != null) {
                    sbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                wb5Var.b();
                return;
        }
    }
}
