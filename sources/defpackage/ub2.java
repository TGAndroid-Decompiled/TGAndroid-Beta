package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ub2 implements Runnable {
    public final byte a;
    public final cc2 b;

    public ub2(cc2 cc2Var, byte b) {
        this.a = b;
        this.b = cc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = cc2Var.n;
                q4b q4bVar = (q4b) atomicReference.get();
                if (q4bVar != null) {
                    cc2Var.removeView(q4bVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = cc2Var.w;
                q4b q4bVar2 = (q4b) atomicReference2.get();
                if (q4bVar2 != null) {
                    cc2Var.removeView(q4bVar2);
                    atomicReference2.set(null);
                    if (!cc2Var.b) {
                        cc2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                cc2Var.n0 = false;
                cc2Var.l0.c(false);
                if (cc2Var.a()) {
                    cc2Var.f();
                    return;
                }
                return;
        }
    }
}
