package defpackage;
public final class dj0 implements Runnable {
    public final byte a;
    public final mj0 b;

    public dj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                xj0 xj0Var = mj0Var.m0;
                syd sydVar = xj0Var.c;
                syd sydVar2 = sydVar;
                if (sydVar == null) {
                    ?? obj = new Object();
                    xj0Var.c = obj;
                    sydVar2 = obj;
                }
                sydVar2.b();
                return;
            default:
                mj0Var.m0.u = false;
                return;
        }
    }
}
