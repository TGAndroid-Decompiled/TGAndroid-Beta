package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class pu9 implements r01, NativeInstance.BroadcastStateCallback {
    public final wu9 a;
    public final NativeInstance b;

    public pu9(wu9 wu9Var, NativeInstance nativeInstance) {
        this.a = wu9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new pa1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new iq9(this.a, this.b, (byte) 10));
    }
}
