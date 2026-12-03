package defpackage;
public final class fn4 implements Runnable {
    public final byte a;
    public final kn4 b;
    public final bn9 c;

    public fn4(kn4 kn4Var, bn9 bn9Var, byte b) {
        this.a = b;
        this.b = kn4Var;
        this.c = bn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn9 bn9Var = this.c;
        kn4 kn4Var = this.b;
        kn4Var.getClass();
        switch (b) {
            case 0:
                pl.f3(new fn4(kn4Var, bn9Var, (byte) 1), 320L);
                return;
            default:
                bn9Var.a(new xl3(kn4Var, (byte) 9));
                return;
        }
    }
}
