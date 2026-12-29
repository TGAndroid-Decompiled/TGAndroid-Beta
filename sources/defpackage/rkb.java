package defpackage;
public final class rkb implements Runnable {
    public final byte a = 1;
    public final skb b;
    public final Runnable c;
    public final boolean d;

    public rkb(skb skbVar, Runnable runnable, boolean z) {
        this.b = skbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        skb skbVar = this.b;
        switch (b) {
            case 0:
                skbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                rlb rlbVar = skbVar.a;
                wm5 wm5Var = rlbVar.X0;
                if (z) {
                    i = 2131744076;
                } else {
                    i = 2131744077;
                }
                wm5Var.a.t(fj6.M0(i, null), false, true);
                wm5Var.invalidate();
                rlbVar.f(true, true);
                rlbVar.d0(true);
                rlbVar.M0.a(false, true);
                rlbVar.N0.b(true, true);
                rlbVar.i0(true, true);
                return;
        }
    }

    public rkb(skb skbVar, boolean z, Runnable runnable) {
        this.b = skbVar;
        this.d = z;
        this.c = runnable;
    }
}
