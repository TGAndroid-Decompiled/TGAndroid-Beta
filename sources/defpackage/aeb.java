package defpackage;
public final class aeb implements Runnable {
    public final byte a;
    public final ceb b;

    public aeb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.e();
                return;
            default:
                cebVar.b();
                return;
        }
    }
}
