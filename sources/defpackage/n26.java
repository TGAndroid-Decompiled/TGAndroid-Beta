package defpackage;
public final class n26 implements Runnable {
    public final byte a;
    public final p26 b;
    public final fi8 c;

    public n26(p26 p26Var, fi8 fi8Var, byte b) {
        this.a = b;
        this.b = p26Var;
        this.c = fi8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi8 fi8Var = this.c;
        p26 p26Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new n26(p26Var, fi8Var, (byte) 1));
                return;
            default:
                p26Var.i = fi8Var.a;
                return;
        }
    }
}
