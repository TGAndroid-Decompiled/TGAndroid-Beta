package defpackage;
public final class hf5 implements Runnable {
    public final byte a;
    public final if5 b;

    public hf5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = if5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new hf5(if5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = if5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                if5Var.b();
                return;
        }
    }
}
