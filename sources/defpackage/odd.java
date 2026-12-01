package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class odd extends s25 {
    public final jpb F;

    public odd(Context context, Looper looper, df4 df4Var, jpb jpbVar, z25 z25Var, a35 a35Var) {
        super(270, df4Var, z25Var, a35Var, context, looper);
        this.F = jpbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof gdd) {
            return (gdd) queryLocalInterface;
        }
        return new k9d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ga4[] f() {
        return hod.c;
    }

    @Override
    public final Bundle h() {
        jpb jpbVar = this.F;
        jpbVar.getClass();
        Bundle bundle = new Bundle();
        String str = jpbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 203400000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override
    public final boolean p() {
        return true;
    }
}
