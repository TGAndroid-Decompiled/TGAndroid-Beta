package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class red extends n35 {
    public final hqb F;

    public red(Context context, Looper looper, zf4 zf4Var, hqb hqbVar, u35 u35Var, v35 v35Var) {
        super(270, zf4Var, u35Var, v35Var, context, looper);
        this.F = hqbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof jed) {
            return (jed) queryLocalInterface;
        }
        return new nad(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final bb4[] f() {
        return lpd.c;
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
