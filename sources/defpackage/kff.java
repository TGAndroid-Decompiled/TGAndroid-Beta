package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class kff extends sb5 {
    public final wnd F;

    public kff(Context context, Looper looper, tl4 tl4Var, wnd wndVar, yb5 yb5Var, zb5 zb5Var) {
        super(270, tl4Var, yb5Var, zb5Var, context, looper);
        this.F = wndVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof aff) {
            return (aff) queryLocalInterface;
        }
        return new ebf(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ig4[] f() {
        return cqf.c;
    }

    @Override
    public final Bundle h() {
        wnd wndVar = this.F;
        wndVar.getClass();
        Bundle bundle = new Bundle();
        String str = wndVar.a;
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
