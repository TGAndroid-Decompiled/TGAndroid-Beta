package defpackage;
public final class jwd implements Runnable {
    public final byte a;
    public final mwd b;

    public jwd(mwd mwdVar, byte b) {
        this.a = b;
        this.b = mwdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
