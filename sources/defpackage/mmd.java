package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class mmd extends k65 {
    public final xwb F;

    public mmd(Context context, Looper looper, eh4 eh4Var, xwb xwbVar, q65 q65Var, r65 r65Var) {
        super(270, eh4Var, q65Var, r65Var, context, looper);
        this.F = xwbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof emd) {
            return (emd) queryLocalInterface;
        }
        return new iid(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final vb4[] f() {
        return bxd.c;
    }

    @Override
    public final Bundle h() {
        xwb xwbVar = this.F;
        xwbVar.getClass();
        Bundle bundle = new Bundle();
        String str = xwbVar.a;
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
