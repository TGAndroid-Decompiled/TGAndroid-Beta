package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class e82 implements Runnable {
    public final byte a;
    public final m82 b;

    public e82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = m82Var.n;
                xpa xpaVar = (xpa) atomicReference.get();
                if (xpaVar != null) {
                    m82Var.removeView(xpaVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = m82Var.w;
                xpa xpaVar2 = (xpa) atomicReference2.get();
                if (xpaVar2 != null) {
                    m82Var.removeView(xpaVar2);
                    atomicReference2.set(null);
                    if (!m82Var.b) {
                        m82Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                m82Var.k0 = false;
                m82Var.i0.c(false);
                if (m82Var.a()) {
                    m82Var.f();
                    return;
                }
                return;
        }
    }
}
