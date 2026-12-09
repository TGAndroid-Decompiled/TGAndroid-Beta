package defpackage;
public final class oeb implements Runnable {
    public final byte a;
    public final qeb b;

    public oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.e();
                return;
            default:
                qebVar.b();
                return;
        }
    }
}
