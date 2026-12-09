package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class ux9 implements o11, NativeInstance.BroadcastStateCallback {
    public final cy9 a;
    public final NativeInstance b;

    public ux9(cy9 cy9Var, NativeInstance nativeInstance) {
        this.a = cy9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new mb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new hj9(this.a, this.b, (byte) 29));
    }
}
