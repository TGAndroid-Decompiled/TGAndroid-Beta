package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class s92 implements Runnable {
    public final byte a;
    public final aa2 b;

    public s92(aa2 aa2Var, byte b) {
        this.a = b;
        this.b = aa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aa2 aa2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = aa2Var.n;
                sva svaVar = (sva) atomicReference.get();
                if (svaVar != null) {
                    aa2Var.removeView(svaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = aa2Var.w;
                sva svaVar2 = (sva) atomicReference2.get();
                if (svaVar2 != null) {
                    aa2Var.removeView(svaVar2);
                    atomicReference2.set(null);
                    if (!aa2Var.b) {
                        aa2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                aa2Var.k0 = false;
                aa2Var.i0.c(false);
                if (aa2Var.a()) {
                    aa2Var.f();
                    return;
                }
                return;
        }
    }
}
