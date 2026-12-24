package defpackage;
public final class nl0 implements Runnable {
    public final byte a;
    public final wl0 b;

    public nl0(wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                hm0 hm0Var = wl0Var.p0;
                mhe mheVar = hm0Var.c;
                mhe mheVar2 = mheVar;
                if (mheVar == null) {
                    ?? obj = new Object();
                    hm0Var.c = obj;
                    mheVar2 = obj;
                }
                mheVar2.b();
                return;
            default:
                wl0Var.p0.u = false;
                return;
        }
    }
}
