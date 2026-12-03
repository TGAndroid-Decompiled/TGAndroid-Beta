package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class qed extends m35 {
    public final gqb F;

    public qed(Context context, Looper looper, yf4 yf4Var, gqb gqbVar, t35 t35Var, u35 u35Var) {
        super(270, yf4Var, t35Var, u35Var, context, looper);
        this.F = gqbVar;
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
    public final ab4[] f() {
        return kpd.c;
    }

    @Override
    public final Bundle h() {
        gqb gqbVar = this.F;
        gqbVar.getClass();
        Bundle bundle = new Bundle();
        String str = gqbVar.a;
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
