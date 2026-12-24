package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ewd extends yb5 {
    public final r4c F;

    public ewd(Context context, Looper looper, am4 am4Var, r4c r4cVar, ec5 ec5Var, fc5 fc5Var) {
        super(270, am4Var, ec5Var, fc5Var, context, looper);
        this.F = r4cVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof uvd) {
            return (uvd) queryLocalInterface;
        }
        return new yrd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final pg4[] f() {
        return s6e.c;
    }

    @Override
    public final Bundle h() {
        r4c r4cVar = this.F;
        r4cVar.getClass();
        Bundle bundle = new Bundle();
        String str = r4cVar.a;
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
