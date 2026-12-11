package defpackage;
public final class tn4 implements Runnable {
    public final byte a;
    public final yn4 b;
    public final ox9 c;

    public tn4(yn4 yn4Var, ox9 ox9Var, byte b) {
        this.a = b;
        this.b = yn4Var;
        this.c = ox9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ox9 ox9Var = this.c;
        yn4 yn4Var = this.b;
        yn4Var.getClass();
        switch (b) {
            case 0:
                am.g3(new tn4(yn4Var, ox9Var, (byte) 1), 320L);
                return;
            default:
                ox9Var.a(new fm3(yn4Var, (byte) 9));
                return;
        }
    }
}
