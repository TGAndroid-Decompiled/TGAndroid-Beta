package defpackage;
public final class gg4 implements Runnable {
    public final byte a;
    public final tg4 b;

    public gg4(tg4 tg4Var, byte b) {
        this.a = b;
        this.b = tg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tg4 tg4Var = this.b;
        switch (b) {
            case 0:
                tg4Var.C();
                return;
            default:
                tg4Var.requestLayout();
                return;
        }
    }
}
