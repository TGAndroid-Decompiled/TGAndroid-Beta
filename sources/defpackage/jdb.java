package defpackage;
public final class jdb implements Runnable {
    public final byte a;
    public final ldb b;

    public jdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                ldbVar.e();
                return;
            default:
                ldbVar.b();
                return;
        }
    }
}
