package defpackage;

import java.lang.ref.WeakReference;
public final class ek0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public ek0(qk0 qk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(qk0Var);
                return;
            default:
                this.b = new WeakReference(qk0Var);
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((fk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public ek0(fk0 fk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(fk0Var);
    }
}
