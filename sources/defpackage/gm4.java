package defpackage;
public final class gm4 implements Runnable {
    public final byte a;
    public final wrb b;

    public gm4(wrb wrbVar, byte b) {
        this.a = b;
        this.b = wrbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wrb wrbVar = this.b;
        switch (b) {
            case 0:
                lq7.e().k(274, wrbVar, Boolean.TRUE, null, -1);
                return;
            default:
                wrbVar.r();
                return;
        }
    }
}
