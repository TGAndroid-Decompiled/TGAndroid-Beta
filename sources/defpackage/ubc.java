package defpackage;
public final class ubc implements Runnable {
    public final byte a;
    public final ybc b;

    public ubc(ybc ybcVar, byte b) {
        this.a = b;
        this.b = ybcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
