package defpackage;
public final class uz6 implements Runnable {
    public final byte a;
    public final vz6 b;

    public uz6(vz6 vz6Var, byte b) {
        this.a = b;
        this.b = vz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
