package defpackage;
public final class ruc implements Runnable {
    public final byte a;
    public final uuc b;

    public ruc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                uucVar.i();
                return;
            default:
                Runnable runnable = uucVar.d0;
                uucVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
