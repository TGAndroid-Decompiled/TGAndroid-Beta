package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class qu9 implements r01, NativeInstance.BroadcastStateCallback {
    public final xu9 a;
    public final NativeInstance b;

    public qu9(xu9 xu9Var, NativeInstance nativeInstance) {
        this.a = xu9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        gl.d3(new pa1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new ko9(this.a, this.b, (byte) 11));
    }
}
