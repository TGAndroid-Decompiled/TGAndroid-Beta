package defpackage;
public final class si0 implements Runnable {
    public final byte a;
    public final bj0 b;

    public si0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                mj0 mj0Var = bj0Var.m0;
                ovd ovdVar = mj0Var.c;
                ovd ovdVar2 = ovdVar;
                if (ovdVar == null) {
                    ?? obj = new Object();
                    mj0Var.c = obj;
                    ovdVar2 = obj;
                }
                ovdVar2.b();
                return;
            default:
                bj0Var.m0.u = false;
                return;
        }
    }
}
