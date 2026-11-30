package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class gs9 implements g01, NativeInstance.BroadcastStateCallback {
    public final ns9 a;
    public final NativeInstance b;

    public gs9(ns9 ns9Var, NativeInstance nativeInstance) {
        this.a = ns9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new da1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new ep9(this.a, this.b, (byte) 9));
    }
}
