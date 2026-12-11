package defpackage;
public final class jeb implements Runnable {
    public final byte a;
    public final leb b;

    public jeb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                lebVar.e();
                return;
            default:
                lebVar.b();
                return;
        }
    }
}
