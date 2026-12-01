package defpackage;
public final class n25 implements Runnable {
    public final byte a;
    public final wz3 b;
    public final int c;

    public n25(wz3 wz3Var, int i, byte b) {
        this.a = b;
        this.b = wz3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wz3 wz3Var = this.b;
        switch (b) {
            case 0:
                mz6 mz6Var = ((p25) ((un3) wz3Var.f).d).d;
                if (mz6Var != null) {
                    mz6Var.j(i);
                    return;
                }
                return;
            default:
                mz6 mz6Var2 = ((p25) ((un3) wz3Var.f).d).d;
                if (mz6Var2 != null) {
                    mz6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
