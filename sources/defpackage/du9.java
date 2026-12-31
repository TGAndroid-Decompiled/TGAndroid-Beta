package defpackage;

import org.telegram.messenger.voip.NativeInstance;
public final class du9 implements m11, NativeInstance.BroadcastStateCallback {
    public final iu9 a;
    public final NativeInstance b;

    public du9(iu9 iu9Var, NativeInstance nativeInstance) {
        this.a = iu9Var;
        this.b = nativeInstance;
    }

    @Override
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        pm.h3(new db1(this.a, this.b, z2, z, (byte) 5));
    }

    @Override
    public final void onRejoinRequested() {
        pm.h3(new cj9(this.a, this.b, (byte) 17));
    }
}
