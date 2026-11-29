package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class a92 implements Runnable {
    public final byte a;
    public final i92 b;

    public a92(i92 i92Var, byte b) {
        this.a = b;
        this.b = i92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = i92Var.n;
                yoa yoaVar = (yoa) atomicReference.get();
                if (yoaVar != null) {
                    i92Var.removeView(yoaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = i92Var.w;
                yoa yoaVar2 = (yoa) atomicReference2.get();
                if (yoaVar2 != null) {
                    i92Var.removeView(yoaVar2);
                    atomicReference2.set(null);
                    if (!i92Var.b) {
                        i92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                i92Var.k0 = false;
                i92Var.i0.c(false);
                if (i92Var.a()) {
                    i92Var.f();
                    return;
                }
                return;
        }
    }
}
