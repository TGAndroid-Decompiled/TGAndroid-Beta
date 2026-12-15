package defpackage;
public final class lj2 implements Runnable {
    public final byte a;
    public final mj2 b;

    public lj2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = mj2Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    return;
                }
                return;
        }
    }
}
