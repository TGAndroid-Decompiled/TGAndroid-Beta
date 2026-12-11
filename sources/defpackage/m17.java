package defpackage;
public final class m17 implements Runnable {
    public final byte a;
    public final n17 b;

    public m17(n17 n17Var, byte b) {
        this.a = b;
        this.b = n17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
