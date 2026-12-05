package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ggd extends w35 {
    public final urb F;

    public ggd(Context context, Looper looper, jg4 jg4Var, urb urbVar, d45 d45Var, e45 e45Var) {
        super(270, jg4Var, d45Var, e45Var, context, looper);
        this.F = urbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof xfd) {
            return (xfd) queryLocalInterface;
        }
        return new bcd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ab4[] f() {
        return ard.c;
    }

    @Override
    public final Bundle h() {
        urb urbVar = this.F;
        urbVar.getClass();
        Bundle bundle = new Bundle();
        String str = urbVar.a;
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
