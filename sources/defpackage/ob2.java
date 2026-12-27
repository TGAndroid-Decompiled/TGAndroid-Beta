package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ob2 implements Runnable {
    public final byte a;
    public final wb2 b;

    public ob2(wb2 wb2Var, byte b) {
        this.a = b;
        this.b = wb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb2 wb2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = wb2Var.n;
                i5b i5bVar = (i5b) atomicReference.get();
                if (i5bVar != null) {
                    wb2Var.removeView(i5bVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = wb2Var.w;
                i5b i5bVar2 = (i5b) atomicReference2.get();
                if (i5bVar2 != null) {
                    wb2Var.removeView(i5bVar2);
                    atomicReference2.set(null);
                    if (!wb2Var.b) {
                        wb2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                wb2Var.n0 = false;
                wb2Var.l0.c(false);
                if (wb2Var.a()) {
                    wb2Var.f();
                    return;
                }
                return;
        }
    }
}
