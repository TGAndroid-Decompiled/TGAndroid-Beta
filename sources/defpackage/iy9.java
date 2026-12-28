package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class iy9 implements w11, NativeInstance.BroadcastStateCallback {
    public final ny9 a;
    public final NativeInstance b;

    public iy9(ny9 ny9Var, NativeInstance nativeInstance) {
        this.a = ny9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        nm.h3(new rb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        nm.h3(new or9(this.a, this.b, (byte) 12));
    }
}
