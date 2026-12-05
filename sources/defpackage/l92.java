package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class l92 implements Runnable {
    public final byte a;
    public final t92 b;

    public l92(t92 t92Var, byte b) {
        this.a = b;
        this.b = t92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t92 t92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = t92Var.n;
                gta gtaVar = (gta) atomicReference.get();
                if (gtaVar != null) {
                    t92Var.removeView(gtaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = t92Var.w;
                gta gtaVar2 = (gta) atomicReference2.get();
                if (gtaVar2 != null) {
                    t92Var.removeView(gtaVar2);
                    atomicReference2.set(null);
                    if (!t92Var.b) {
                        t92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                t92Var.k0 = false;
                t92Var.i0.c(false);
                if (t92Var.a()) {
                    t92Var.f();
                    return;
                }
                return;
        }
    }
}
