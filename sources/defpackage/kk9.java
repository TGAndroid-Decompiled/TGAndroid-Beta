package defpackage;
public final class kk9 implements Runnable {
    public final byte a;
    public final ir0 b;
    public final yj9 c;

    public kk9(ir0 ir0Var, yj9 yj9Var, byte b) {
        this.a = b;
        this.b = ir0Var;
        this.c = yj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yj9 yj9Var = this.c;
        ir0 ir0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new kk9(ir0Var, yj9Var, (byte) 1));
                return;
            default:
                ir0Var.removeView(yj9Var);
                return;
        }
    }
}
