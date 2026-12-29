package defpackage;
public final class sy0 implements Runnable {
    public final byte a;
    public final pva b;

    public sy0(pva pvaVar, byte b) {
        this.a = b;
        this.b = pvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pva pvaVar = this.b;
        switch (b) {
            case 0:
                pvaVar.a(true);
                return;
            case 1:
                pvaVar.a(true);
                return;
            case 2:
                pvaVar.a(true);
                return;
            case 3:
                if (!pvaVar.L && pvaVar.c0) {
                    pvaVar.e();
                    return;
                }
                return;
            default:
                pvaVar.a(true);
                return;
        }
    }
}
