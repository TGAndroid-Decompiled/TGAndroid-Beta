package defpackage;
public final class gf5 implements Runnable {
    public final byte a;
    public final hf5 b;

    public gf5(hf5 hf5Var, byte b) {
        this.a = b;
        this.b = hf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hf5 hf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = hf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new gf5(hf5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = hf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                hf5Var.b();
                return;
        }
    }
}
