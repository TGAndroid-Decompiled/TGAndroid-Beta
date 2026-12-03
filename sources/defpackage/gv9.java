package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class gv9 implements e11, NativeInstance.BroadcastStateCallback {
    public final nv9 a;
    public final NativeInstance b;

    public gv9(nv9 nv9Var, NativeInstance nativeInstance) {
        this.a = nv9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pl.e3(new cb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new zo9(this.a, this.b, (byte) 11));
    }
}
