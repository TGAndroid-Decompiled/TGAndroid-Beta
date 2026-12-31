package defpackage;
public final class jze implements Runnable {
    public final byte a;
    public final mze b;

    public jze(mze mzeVar, byte b) {
        this.a = b;
        this.b = mzeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
