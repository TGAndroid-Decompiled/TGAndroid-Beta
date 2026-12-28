package defpackage;
public final class lne implements Runnable {
    public final byte a;
    public final one b;

    public lne(one oneVar, byte b) {
        this.a = b;
        this.b = oneVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
