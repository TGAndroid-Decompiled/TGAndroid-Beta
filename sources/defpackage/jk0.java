package defpackage;

import java.lang.ref.WeakReference;
public final class jk0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public jk0(vk0 vk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(vk0Var);
                return;
            default:
                this.b = new WeakReference(vk0Var);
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
                    ((kk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public jk0(kk0 kk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(kk0Var);
    }
}
