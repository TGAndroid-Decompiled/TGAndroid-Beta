package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class gxd extends s25 {
    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        if (queryLocalInterface instanceof h3e) {
            return (h3e) queryLocalInterface;
        }
        return new h3e(iBinder);
    }

    @Override
    public final ga4[] f() {
        return mud.b;
    }

    @Override
    public final int i() {
        return 261200000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override
    public final boolean x() {
        return true;
    }
}
