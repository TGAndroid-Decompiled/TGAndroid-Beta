package defpackage;
public final class kd5 implements Runnable {
    public final byte a;
    public final md5 b;

    public kd5(md5 md5Var, byte b) {
        this.a = b;
        this.b = md5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        md5 md5Var = this.b;
        switch (b) {
            case 0:
                nd5.d(md5Var);
                return;
            default:
                nd5.d(md5Var);
                return;
        }
    }
}
