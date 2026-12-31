package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class dhg extends w45 {
    public final gre F;

    public dhg(Context context, Looper looper, xf4 xf4Var, gre greVar, c55 c55Var, d55 d55Var) {
        super(270, xf4Var, c55Var, d55Var, context, looper);
        this.F = greVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof vgg) {
            return (vgg) queryLocalInterface;
        }
        return new ycg(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final sa4[] f() {
        return urg.c;
    }

    @Override
    public final Bundle h() {
        gre greVar = this.F;
        greVar.getClass();
        Bundle bundle = new Bundle();
        String str = greVar.a;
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
