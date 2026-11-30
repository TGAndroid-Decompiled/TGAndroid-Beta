package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class d82 implements Runnable {
    public final byte a;
    public final l82 b;

    public d82(l82 l82Var, byte b) {
        this.a = b;
        this.b = l82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l82 l82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = l82Var.n;
                qoa qoaVar = (qoa) atomicReference.get();
                if (qoaVar != null) {
                    l82Var.removeView(qoaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = l82Var.w;
                qoa qoaVar2 = (qoa) atomicReference2.get();
                if (qoaVar2 != null) {
                    l82Var.removeView(qoaVar2);
                    atomicReference2.set(null);
                    if (!l82Var.b) {
                        l82Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                l82Var.k0 = false;
                l82Var.i0.c(false);
                if (l82Var.a()) {
                    l82Var.f();
                    return;
                }
                return;
        }
    }
}
