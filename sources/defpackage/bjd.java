package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class bjd extends z55 {
    public final pub F;

    public bjd(Context context, Looper looper, hh4 hh4Var, pub pubVar, g65 g65Var, h65 h65Var) {
        super(270, hh4Var, g65Var, h65Var, context, looper);
        this.F = pubVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof sid) {
            return (sid) queryLocalInterface;
        }
        return new wed(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final yb4[] f() {
        return utd.c;
    }

    @Override
    public final Bundle h() {
        pub pubVar = this.F;
        pubVar.getClass();
        Bundle bundle = new Bundle();
        String str = pubVar.a;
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
