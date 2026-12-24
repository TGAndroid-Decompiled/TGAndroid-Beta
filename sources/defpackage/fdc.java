package defpackage;
public final class fdc implements Runnable {
    public final byte a;
    public final idc b;

    public fdc(idc idcVar, byte b) {
        this.a = b;
        this.b = idcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
