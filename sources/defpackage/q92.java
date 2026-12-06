package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class q92 implements Runnable {
    public final byte a;
    public final y92 b;

    public q92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = y92Var.n;
                tta ttaVar = (tta) atomicReference.get();
                if (ttaVar != null) {
                    y92Var.removeView(ttaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = y92Var.w;
                tta ttaVar2 = (tta) atomicReference2.get();
                if (ttaVar2 != null) {
                    y92Var.removeView(ttaVar2);
                    atomicReference2.set(null);
                    if (!y92Var.b) {
                        y92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                y92Var.k0 = false;
                y92Var.i0.c(false);
                if (y92Var.a()) {
                    y92Var.f();
                    return;
                }
                return;
        }
    }
}
