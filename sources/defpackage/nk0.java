package defpackage;
public final class nk0 implements Runnable {
    public final byte a;
    public final wk0 b;

    public nk0(wk0 wk0Var, byte b) {
        this.a = b;
        this.b = wk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk0 wk0Var = this.b;
        switch (b) {
            case 0:
                hl0 hl0Var = wk0Var.p0;
                wee weeVar = hl0Var.c;
                wee weeVar2 = weeVar;
                if (weeVar == null) {
                    ?? obj = new Object();
                    hl0Var.c = obj;
                    weeVar2 = obj;
                }
                weeVar2.b();
                return;
            default:
                wk0Var.p0.u = false;
                return;
        }
    }
}
