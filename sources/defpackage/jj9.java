package defpackage;
public final class jj9 implements Runnable {
    public final byte a;
    public final kj9 b;

    public jj9(kj9 kj9Var, byte b) {
        this.a = b;
        this.b = kj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj9 kj9Var = this.b;
        switch (b) {
            case 0:
                mj9 mj9Var = kj9Var.b.d;
                if (mj9Var != null) {
                    mj9Var.postRunnable(mj9Var.x);
                    return;
                }
                return;
            case 1:
                mj9 mj9Var2 = kj9Var.b.d;
                if (mj9Var2 != null) {
                    mj9Var2.postRunnable(mj9Var2.x);
                    return;
                }
                return;
            default:
                oj9 oj9Var = kj9Var.b;
                mj9 mj9Var3 = oj9Var.d;
                mj9Var3.getClass();
                mj9Var3.postRunnable(new lj9(mj9Var3, (byte) 1));
                oj9Var.d = null;
                return;
        }
    }
}
