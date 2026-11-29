package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ibd extends w15 {
    public final knb F;

    public ibd(Context context, Looper looper, q0c q0cVar, knb knbVar, c25 c25Var, d25 d25Var) {
        super(270, c25Var, d25Var, q0cVar, context, looper);
        this.F = knbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof abd) {
            return (abd) queryLocalInterface;
        }
        return new e7d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final da4[] f() {
        return wld.c;
    }

    @Override
    public final Bundle h() {
        knb knbVar = this.F;
        knbVar.getClass();
        Bundle bundle = new Bundle();
        String str = knbVar.a;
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
