package defpackage;
public final class jj9 implements Runnable {
    public final byte a;
    public final hr0 b;
    public final yi9 c;

    public jj9(hr0 hr0Var, yi9 yi9Var, byte b) {
        this.a = b;
        this.b = hr0Var;
        this.c = yi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi9 yi9Var = this.c;
        hr0 hr0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jj9(hr0Var, yi9Var, (byte) 1));
                return;
            default:
                hr0Var.removeView(yi9Var);
                return;
        }
    }
}
