package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class djd extends b65 {
    public final rub F;

    public djd(Context context, Looper looper, hh4 hh4Var, rub rubVar, i65 i65Var, j65 j65Var) {
        super(270, hh4Var, i65Var, j65Var, context, looper);
        this.F = rubVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof uid) {
            return (uid) queryLocalInterface;
        }
        return new yed(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final yb4[] f() {
        return wtd.c;
    }

    @Override
    public final Bundle h() {
        rub rubVar = this.F;
        rubVar.getClass();
        Bundle bundle = new Bundle();
        String str = rubVar.a;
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
