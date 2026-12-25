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
                gge ggeVar = hm0Var.c;
                gge ggeVar2 = ggeVar;
                if (ggeVar == null) {
                    ?? obj = new Object();
                    hm0Var.c = obj;
                    ggeVar2 = obj;
                }
                ggeVar2.b();
                return;
            default:
                wl0Var.p0.u = false;
                return;
        }
    }
}
