package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class mu9 implements r01, NativeInstance.BroadcastStateCallback {
    public final tu9 a;
    public final NativeInstance b;

    public mu9(tu9 tu9Var, NativeInstance nativeInstance) {
        this.a = tu9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new pa1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new fq9(this.a, this.b, (byte) 10));
    }
}
