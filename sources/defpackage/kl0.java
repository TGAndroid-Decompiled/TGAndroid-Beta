package defpackage;
public final class kl0 implements Runnable {
    public final byte a;
    public final tl0 b;

    public kl0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                em0 em0Var = tl0Var.p0;
                v0g v0gVar = em0Var.c;
                v0g v0gVar2 = v0gVar;
                if (v0gVar == null) {
                    ?? obj = new Object();
                    em0Var.c = obj;
                    v0gVar2 = obj;
                }
                v0gVar2.b();
                return;
            default:
                tl0Var.p0.u = false;
                return;
        }
    }
}
