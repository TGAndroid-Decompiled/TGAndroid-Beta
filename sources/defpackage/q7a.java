package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class q7a implements Runnable {
    public final byte a;
    public final NativeInstance b;

    public q7a(NativeInstance nativeInstance, byte b) {
        this.a = b;
        this.b = nativeInstance;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.stopGroup();
    }
}
