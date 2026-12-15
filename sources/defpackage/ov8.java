package defpackage;
public final class ov8 implements Runnable {
    public final byte a;
    public final tv8 b;

    public ov8(tv8 tv8Var, byte b) {
        this.a = b;
        this.b = tv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv8 tv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = tv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    return;
                }
                return;
            default:
                tv8Var.a();
                return;
        }
    }
}
