package defpackage;

import android.os.IBinder;
public final class hmd extends led {
    public hmd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.internal.ICastDeviceController", (byte) 3);
    }

    public final void Z() {
        W(R(), 1);
    }
}
