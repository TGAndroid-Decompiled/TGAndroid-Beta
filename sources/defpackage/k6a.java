package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class k6a implements e21, NativeInstance.BroadcastStateCallback {
    public final q6a a;
    public final NativeInstance b;

    public k6a(q6a q6aVar, NativeInstance nativeInstance) {
        this.a = q6aVar;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cm.f3(new gc1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        cm.f3(new ay9(this.a, this.b, (byte) 13));
    }
}
