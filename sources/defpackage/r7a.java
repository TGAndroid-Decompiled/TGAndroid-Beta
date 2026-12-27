package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class r7a implements y21, NativeInstance.BroadcastStateCallback {
    public final x7a a;
    public final NativeInstance b;

    public r7a(x7a x7aVar, NativeInstance nativeInstance) {
        this.a = x7aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        an.h3(new zc1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        an.h3(new wy9(this.a, this.b, (byte) 15));
    }
}
