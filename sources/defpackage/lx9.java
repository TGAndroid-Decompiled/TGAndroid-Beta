package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class lx9 implements o11, NativeInstance.BroadcastStateCallback {
    public final tx9 a;
    public final NativeInstance b;

    public lx9(tx9 tx9Var, NativeInstance nativeInstance) {
        this.a = tx9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        am.f3(new mb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        am.f3(new yi9(this.a, this.b, (byte) 29));
    }
}
