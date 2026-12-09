package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class u92 implements Runnable {
    public final byte a;
    public final ca2 b;

    public u92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = ca2Var.n;
                qua quaVar = (qua) atomicReference.get();
                if (quaVar != null) {
                    ca2Var.removeView(quaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = ca2Var.w;
                qua quaVar2 = (qua) atomicReference2.get();
                if (quaVar2 != null) {
                    ca2Var.removeView(quaVar2);
                    atomicReference2.set(null);
                    if (!ca2Var.b) {
                        ca2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ca2Var.k0 = false;
                ca2Var.i0.c(false);
                if (ca2Var.a()) {
                    ca2Var.f();
                    return;
                }
                return;
        }
    }
}
