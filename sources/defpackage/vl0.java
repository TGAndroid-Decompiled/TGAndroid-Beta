package defpackage;

import java.lang.ref.WeakReference;
public final class vl0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public vl0(hm0 hm0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(hm0Var);
                return;
            default:
                this.b = new WeakReference(hm0Var);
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
                    ((wl0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public vl0(wl0 wl0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(wl0Var);
    }
}
