package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class hfd extends m35 {
    public final gfd F;

    public hfd(Context context, Looper looper, yf4 yf4Var, gfd gfdVar, t35 t35Var, u35 u35Var) {
        super(68, yf4Var, t35Var, u35Var, context, looper);
        gfdVar = gfdVar == null ? gfd.c : gfdVar;
        pib pibVar = new pib((byte) 12, false);
        pibVar.b = Boolean.FALSE;
        gfd gfdVar2 = gfd.c;
        gfdVar.getClass();
        pibVar.b = Boolean.valueOf(gfdVar.a);
        pibVar.c = gfdVar.b;
        pibVar.c = bfd.a();
        this.F = new gfd(pibVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof jfd) {
            return (jfd) queryLocalInterface;
        }
        return new mad(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        gfd gfdVar = this.F;
        gfdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gfdVar.a);
        bundle.putString("log_session_id", gfdVar.b);
        return bundle;
    }

    @Override
    public final int i() {
        return 12800000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
