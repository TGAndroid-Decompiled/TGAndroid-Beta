package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class ry9 implements o11, NativeInstance.BroadcastStateCallback {
    public final yy9 a;
    public final NativeInstance b;

    public ry9(yy9 yy9Var, NativeInstance nativeInstance) {
        this.a = yy9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new ak9(this.a, this.b, (byte) 29));
    }
}
