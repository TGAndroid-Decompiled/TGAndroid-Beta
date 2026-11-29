package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class os9 implements f11, NativeInstance.BroadcastStateCallback {
    public final vs9 a;
    public final NativeInstance b;

    public os9(vs9 vs9Var, NativeInstance nativeInstance) {
        this.a = vs9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        hm.c3(new db1(this.a, this.b, z2, z, (byte) 4));
    }

    @Override
    public final void onRejoinRequested() {
        hm.c3(new op9(this.a, this.b, (byte) 7));
    }
}
