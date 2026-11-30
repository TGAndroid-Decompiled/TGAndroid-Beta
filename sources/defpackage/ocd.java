package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ocd extends v15 {
    public final gob F;

    public ocd(Context context, Looper looper, ie4 ie4Var, gob gobVar, b25 b25Var, c25 c25Var) {
        super(270, ie4Var, b25Var, c25Var, context, looper);
        this.F = gobVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof gcd) {
            return (gcd) queryLocalInterface;
        }
        return new k8d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final l94[] f() {
        return gnd.c;
    }

    @Override
    public final Bundle h() {
        gob gobVar = this.F;
        gobVar.getClass();
        Bundle bundle = new Bundle();
        String str = gobVar.a;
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
