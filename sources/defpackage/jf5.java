package defpackage;
public final class jf5 implements Runnable {
    public final byte a;
    public final kf5 b;

    public jf5(kf5 kf5Var, byte b) {
        this.a = b;
        this.b = kf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kf5 kf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = kf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new jf5(kf5Var, (byte) 2), 16L);
                return;
            case 1:
                wb wbVar2 = kf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                kf5Var.b();
                return;
        }
    }
}
