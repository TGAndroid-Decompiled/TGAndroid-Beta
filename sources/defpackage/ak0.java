package defpackage;

import java.lang.ref.WeakReference;
public final class ak0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public ak0(mk0 mk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(mk0Var);
                return;
            default:
                this.b = new WeakReference(mk0Var);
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
                    ((bk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((mk0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((mk0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public ak0(bk0 bk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(bk0Var);
    }
}
