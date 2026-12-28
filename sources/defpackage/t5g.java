package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class t5g extends p75 {
    public final ife F;

    public t5g(Context context, Looper looper, ai4 ai4Var, ife ifeVar, w75 w75Var, x75 x75Var) {
        super(270, ai4Var, w75Var, x75Var, context, looper);
        this.F = ifeVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof k5g) {
            return (k5g) queryLocalInterface;
        }
        return new o1g(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final sc4[] f() {
        return kgg.c;
    }

    @Override
    public final Bundle h() {
        ife ifeVar = this.F;
        ifeVar.getClass();
        Bundle bundle = new Bundle();
        String str = ifeVar.a;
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
