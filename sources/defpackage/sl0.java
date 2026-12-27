package defpackage;

import java.lang.ref.WeakReference;
public final class sl0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public sl0(em0 em0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(em0Var);
                return;
            default:
                this.b = new WeakReference(em0Var);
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
                    ((tl0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public sl0(tl0 tl0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(tl0Var);
    }
}
