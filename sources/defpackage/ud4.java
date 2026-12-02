package defpackage;
public final class ud4 implements Runnable {
    public final byte a;
    public final zd4 b;

    public ud4(zd4 zd4Var, byte b) {
        this.a = b;
        this.b = zd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zd4Var.l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                Runnable runnable2 = zd4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
