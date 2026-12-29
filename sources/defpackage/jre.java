package defpackage;
public final class jre implements Runnable {
    public final byte a;
    public final pre b;

    public jre(pre preVar, byte b) {
        this.a = b;
        this.b = preVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pre preVar = this.b;
        switch (b) {
            case 0:
                preVar.b(false);
                return;
            case 1:
                preVar.c();
                return;
            default:
                preVar.b(false);
                return;
        }
    }
}
