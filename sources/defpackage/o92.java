package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class o92 implements Runnable {
    public final byte a;
    public final v92 b;

    public o92(v92 v92Var, byte b) {
        this.a = b;
        this.b = v92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v92 v92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = v92Var.n;
                bwa bwaVar = (bwa) atomicReference.get();
                if (bwaVar != null) {
                    v92Var.removeView(bwaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = v92Var.w;
                bwa bwaVar2 = (bwa) atomicReference2.get();
                if (bwaVar2 != null) {
                    v92Var.removeView(bwaVar2);
                    atomicReference2.set(null);
                    if (!v92Var.b) {
                        v92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                v92Var.n0 = false;
                v92Var.l0.c(false);
                if (v92Var.a()) {
                    v92Var.f();
                    return;
                }
                return;
        }
    }
}
