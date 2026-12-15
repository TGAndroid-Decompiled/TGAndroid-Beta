package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class qid extends w55 {
    public final gub F;

    public qid(Context context, Looper looper, eh4 eh4Var, gub gubVar, d65 d65Var, e65 e65Var) {
        super(270, eh4Var, d65Var, e65Var, context, looper);
        this.F = gubVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof hid) {
            return (hid) queryLocalInterface;
        }
        return new led(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final vb4[] f() {
        return itd.c;
    }

    @Override
    public final Bundle h() {
        gub gubVar = this.F;
        gubVar.getClass();
        Bundle bundle = new Bundle();
        String str = gubVar.a;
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
