package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class m92 implements Runnable {
    public final byte a;
    public final u92 b;

    public m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = u92Var.n;
                ura uraVar = (ura) atomicReference.get();
                if (uraVar != null) {
                    u92Var.removeView(uraVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = u92Var.w;
                ura uraVar2 = (ura) atomicReference2.get();
                if (uraVar2 != null) {
                    u92Var.removeView(uraVar2);
                    atomicReference2.set(null);
                    if (!u92Var.b) {
                        u92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                u92Var.k0 = false;
                u92Var.i0.c(false);
                if (u92Var.a()) {
                    u92Var.f();
                    return;
                }
                return;
        }
    }
}
