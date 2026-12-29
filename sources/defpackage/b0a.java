package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class b0a implements x11, NativeInstance.BroadcastStateCallback {
    public final g0a a;
    public final NativeInstance b;

    public b0a(g0a g0aVar, NativeInstance nativeInstance) {
        this.a = g0aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        nm.h3(new sb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        nm.h3(new po9(this.a, this.b, (byte) 17));
    }
}
