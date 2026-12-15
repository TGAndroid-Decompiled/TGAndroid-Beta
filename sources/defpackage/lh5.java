package defpackage;
public final class lh5 implements Runnable {
    public final byte a;
    public final mh5 b;

    public lh5(mh5 mh5Var, byte b) {
        this.a = b;
        this.b = mh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mh5 mh5Var = this.b;
        switch (b) {
            case 0:
                int width = mh5Var.getWidth();
                int height = mh5Var.getHeight();
                if (mh5Var.w && !mh5Var.y && width > 0 && height > 0 && !mh5Var.a.isEmpty() && mh5Var.F > 0.0f && mh5Var.b() && Math.abs(Math.log((width / height) / mh5Var.F)) > 0.06d) {
                    mh5Var.f(true);
                    return;
                }
                return;
            default:
                if (mh5Var.y) {
                    mh5Var.g();
                    mh5Var.post(new lh5(mh5Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
