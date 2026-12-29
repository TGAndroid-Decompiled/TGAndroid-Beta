package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class n9g extends q75 {
    public final eie F;

    public n9g(Context context, Looper looper, bi4 bi4Var, eie eieVar, x75 x75Var, y75 y75Var) {
        super(270, bi4Var, x75Var, y75Var, context, looper);
        this.F = eieVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof e9g) {
            return (e9g) queryLocalInterface;
        }
        return new i5g(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final tc4[] f() {
        return dkg.c;
    }

    @Override
    public final Bundle h() {
        eie eieVar = this.F;
        eieVar.getClass();
        Bundle bundle = new Bundle();
        String str = eieVar.a;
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
