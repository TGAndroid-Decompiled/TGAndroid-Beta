package defpackage;
public final class ubb implements Runnable {
    public final byte a;
    public final wbb b;

    public ubb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.e();
                return;
            default:
                wbbVar.b();
                return;
        }
    }
}
