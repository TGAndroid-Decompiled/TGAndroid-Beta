package defpackage;
public final class ck0 implements Runnable {
    public final byte a;
    public final lk0 b;

    public ck0(lk0 lk0Var, byte b) {
        this.a = b;
        this.b = lk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lk0 lk0Var = this.b;
        switch (b) {
            case 0:
                wk0 wk0Var = lk0Var.m0;
                u3e u3eVar = wk0Var.c;
                u3e u3eVar2 = u3eVar;
                if (u3eVar == null) {
                    ?? obj = new Object();
                    wk0Var.c = obj;
                    u3eVar2 = obj;
                }
                u3eVar2.b();
                return;
            default:
                lk0Var.m0.u = false;
                return;
        }
    }
}
