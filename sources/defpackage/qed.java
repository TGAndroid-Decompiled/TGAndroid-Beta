package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class qed extends o35 {
    public final hqb F;

    public qed(Context context, Looper looper, ag4 ag4Var, hqb hqbVar, v35 v35Var, w35 w35Var) {
        super(270, ag4Var, v35Var, w35Var, context, looper);
        this.F = hqbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof ied) {
            return (ied) queryLocalInterface;
        }
        return new mad(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final bb4[] f() {
        return kpd.c;
    }

    @Override
    public final Bundle h() {
        hqb hqbVar = this.F;
        hqbVar.getClass();
        Bundle bundle = new Bundle();
        String str = hqbVar.a;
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
