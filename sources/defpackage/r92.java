package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class r92 implements Runnable {
    public final byte a;
    public final z92 b;

    public r92(z92 z92Var, byte b) {
        this.a = b;
        this.b = z92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z92 z92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = z92Var.n;
                xxa xxaVar = (xxa) atomicReference.get();
                if (xxaVar != null) {
                    z92Var.removeView(xxaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = z92Var.w;
                xxa xxaVar2 = (xxa) atomicReference2.get();
                if (xxaVar2 != null) {
                    z92Var.removeView(xxaVar2);
                    atomicReference2.set(null);
                    if (!z92Var.b) {
                        z92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                z92Var.k0 = false;
                z92Var.i0.c(false);
                if (z92Var.a()) {
                    z92Var.f();
                    return;
                }
                return;
        }
    }
}
