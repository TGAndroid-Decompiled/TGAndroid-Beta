package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class rtd extends oa5 {
    public final q2c F;

    public rtd(Context context, Looper looper, wk4 wk4Var, q2c q2cVar, wa5 wa5Var, xa5 xa5Var) {
        super(270, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = q2cVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof htd) {
            return (htd) queryLocalInterface;
        }
        return new kpd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final lf4[] f() {
        return d4e.c;
    }

    @Override
    public final Bundle h() {
        q2c q2cVar = this.F;
        q2cVar.getClass();
        Bundle bundle = new Bundle();
        String str = q2cVar.a;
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
