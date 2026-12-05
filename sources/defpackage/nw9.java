package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class nw9 implements e11, NativeInstance.BroadcastStateCallback {
    public final uw9 a;
    public final NativeInstance b;

    public nw9(uw9 uw9Var, NativeInstance nativeInstance) {
        this.a = uw9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pl.e3(new cb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new hi9(this.a, this.b, (byte) 21));
    }
}
