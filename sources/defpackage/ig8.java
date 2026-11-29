package defpackage;
public final class ig8 implements Runnable {
    public final byte a;
    public final kg8 b;

    public ig8(kg8 kg8Var, byte b) {
        this.a = b;
        this.b = kg8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg8 kg8Var = this.b;
        switch (b) {
            case 0:
                kg8Var.d.a(false);
                return;
            default:
                Runnable runnable = kg8Var.I;
                kg8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = kg8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
