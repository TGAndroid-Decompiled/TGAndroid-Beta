package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class lgd extends c45 {
    public final bsb F;

    public lgd(Context context, Looper looper, ng4 ng4Var, bsb bsbVar, j45 j45Var, k45 k45Var) {
        super(270, ng4Var, j45Var, k45Var, context, looper);
        this.F = bsbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof dgd) {
            return (dgd) queryLocalInterface;
        }
        return new hcd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final eb4[] f() {
        return frd.c;
    }

    @Override
    public final Bundle h() {
        bsb bsbVar = this.F;
        bsbVar.getClass();
        Bundle bundle = new Bundle();
        String str = bsbVar.a;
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
