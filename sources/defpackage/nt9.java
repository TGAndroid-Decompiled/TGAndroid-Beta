package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class nt9 implements g01, NativeInstance.BroadcastStateCallback {
    public final ut9 a;
    public final NativeInstance b;

    public nt9(ut9 ut9Var, NativeInstance nativeInstance) {
        this.a = ut9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        hl.d3(new da1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        hl.d3(new fp9(this.a, this.b, (byte) 10));
    }
}
