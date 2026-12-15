package defpackage;
public final class pv8 implements Runnable {
    public final byte a;
    public final uv8 b;

    public pv8(uv8 uv8Var, byte b) {
        this.a = b;
        this.b = uv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = uv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    return;
                }
                return;
            default:
                uv8Var.a();
                return;
        }
    }
}
