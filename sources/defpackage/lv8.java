package defpackage;
public final class lv8 implements Runnable {
    public final byte a;
    public final qv8 b;

    public lv8(qv8 qv8Var, byte b) {
        this.a = b;
        this.b = qv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv8 qv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = qv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    return;
                }
                return;
            default:
                qv8Var.a();
                return;
        }
    }
}
