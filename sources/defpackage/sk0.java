package defpackage;

import java.lang.ref.WeakReference;
public final class sk0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public sk0(el0 el0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(el0Var);
                return;
            default:
                this.b = new WeakReference(el0Var);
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
                    ((tk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((el0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((el0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public sk0(tk0 tk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(tk0Var);
    }
}
