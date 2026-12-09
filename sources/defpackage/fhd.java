package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class fhd extends h55 {
    public final xsb F;

    public fhd(Context context, Looper looper, rg4 rg4Var, xsb xsbVar, n55 n55Var, o55 o55Var) {
        super(270, rg4Var, n55Var, o55Var, context, looper);
        this.F = xsbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof wgd) {
            return (wgd) queryLocalInterface;
        }
        return new add(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ib4[] f() {
        return xrd.c;
    }

    @Override
    public final Bundle h() {
        xsb xsbVar = this.F;
        xsbVar.getClass();
        Bundle bundle = new Bundle();
        String str = xsbVar.a;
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
