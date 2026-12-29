package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class s7g extends q75 {
    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        if (queryLocalInterface instanceof c9g) {
            return (c9g) queryLocalInterface;
        }
        return new i5g(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override
    public final tc4[] f() {
        return dkg.c;
    }

    @Override
    public final int i() {
        return 253600000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override
    public final boolean p() {
        return true;
    }
}
