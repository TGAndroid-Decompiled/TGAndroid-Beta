package defpackage;
public final class o08 implements Runnable {
    public final byte a;
    public final r08 b;

    public o08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.c = null;
                es8 es8Var = r08Var.a;
                if (es8Var != null) {
                    es8Var.a0();
                    return;
                }
                return;
            default:
                r08Var.b();
                return;
        }
    }
}
