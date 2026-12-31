package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class h82 implements Runnable {
    public final byte a;
    public final o82 b;

    public h82(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = o82Var.n;
                kpa kpaVar = (kpa) atomicReference.get();
                if (kpaVar != null) {
                    o82Var.removeView(kpaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = o82Var.w;
                kpa kpaVar2 = (kpa) atomicReference2.get();
                if (kpaVar2 != null) {
                    o82Var.removeView(kpaVar2);
                    atomicReference2.set(null);
                    if (!o82Var.b) {
                        o82Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                o82Var.n0 = false;
                o82Var.l0.c(false);
                if (o82Var.a()) {
                    o82Var.f();
                    return;
                }
                return;
        }
    }
}
