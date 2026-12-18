package defpackage;

import java.lang.ref.WeakReference;
public final class vk0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public vk0(hl0 hl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(hl0Var);
                return;
            default:
                this.b = new WeakReference(hl0Var);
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
                    ((wk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public vk0(wk0 wk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(wk0Var);
    }
}
