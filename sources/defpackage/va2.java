package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class va2 implements Runnable {
    public final byte a;
    public final db2 b;

    public va2(db2 db2Var, byte b) {
        this.a = b;
        this.b = db2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db2 db2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = db2Var.n;
                t3b t3bVar = (t3b) atomicReference.get();
                if (t3bVar != null) {
                    db2Var.removeView(t3bVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = db2Var.w;
                t3b t3bVar2 = (t3b) atomicReference2.get();
                if (t3bVar2 != null) {
                    db2Var.removeView(t3bVar2);
                    atomicReference2.set(null);
                    if (!db2Var.b) {
                        db2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                db2Var.n0 = false;
                db2Var.l0.c(false);
                if (db2Var.a()) {
                    db2Var.f();
                    return;
                }
                return;
        }
    }
}
