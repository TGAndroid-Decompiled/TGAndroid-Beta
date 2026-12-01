package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class sdd extends s25 {
    public final opb F;

    public sdd(Context context, Looper looper, df4 df4Var, opb opbVar, z25 z25Var, a35 a35Var) {
        super(270, df4Var, z25Var, a35Var, context, looper);
        this.F = opbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof kdd) {
            return (kdd) queryLocalInterface;
        }
        return new o9d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ga4[] f() {
        return lod.c;
    }

    @Override
    public final Bundle h() {
        opb opbVar = this.F;
        opbVar.getClass();
        Bundle bundle = new Bundle();
        String str = opbVar.a;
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
