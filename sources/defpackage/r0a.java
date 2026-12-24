package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class r0a implements l11, NativeInstance.BroadcastStateCallback {
    public final x0a a;
    public final NativeInstance b;

    public r0a(x0a x0aVar, NativeInstance nativeInstance) {
        this.a = x0aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.g3(new mb1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        bm.g3(new ay9(this.a, this.b, (byte) 5));
    }
}
