package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class fv9 implements d11, NativeInstance.BroadcastStateCallback {
    public final mv9 a;
    public final NativeInstance b;

    public fv9(mv9 mv9Var, NativeInstance nativeInstance) {
        this.a = mv9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        ol.d3(new bb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        ol.d3(new zo9(this.a, this.b, (byte) 11));
    }
}
