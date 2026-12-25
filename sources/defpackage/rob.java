package defpackage;
public final class rob implements Runnable {
    public final byte a;
    public final tob b;

    public rob(tob tobVar, byte b) {
        this.a = b;
        this.b = tobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tob tobVar = this.b;
        switch (b) {
            case 0:
                tobVar.e();
                return;
            default:
                tobVar.b();
                return;
        }
    }
}
