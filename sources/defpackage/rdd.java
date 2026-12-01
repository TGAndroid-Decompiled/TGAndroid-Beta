package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class rdd extends t25 {
    public final mpb F;

    public rdd(Context context, Looper looper, ef4 ef4Var, mpb mpbVar, a35 a35Var, b35 b35Var) {
        super(270, ef4Var, a35Var, b35Var, context, looper);
        this.F = mpbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof jdd) {
            return (jdd) queryLocalInterface;
        }
        return new n9d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ha4[] f() {
        return kod.c;
    }

    @Override
    public final Bundle h() {
        mpb mpbVar = this.F;
        mpbVar.getClass();
        Bundle bundle = new Bundle();
        String str = mpbVar.a;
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
