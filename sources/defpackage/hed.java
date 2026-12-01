package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class hed extends t25 {
    public final ged F;

    public hed(Context context, Looper looper, ef4 ef4Var, ged gedVar, a35 a35Var, b35 b35Var) {
        super(68, ef4Var, a35Var, b35Var, context, looper);
        gedVar = gedVar == null ? ged.c : gedVar;
        pob pobVar = new pob((byte) 9, false);
        pobVar.b = Boolean.FALSE;
        ged gedVar2 = ged.c;
        gedVar.getClass();
        pobVar.b = Boolean.valueOf(gedVar.a);
        pobVar.c = gedVar.b;
        pobVar.c = bed.a();
        this.F = new ged(pobVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof jed) {
            return (jed) queryLocalInterface;
        }
        return new n9d(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        ged gedVar = this.F;
        gedVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gedVar.a);
        bundle.putString("log_session_id", gedVar.b);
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
