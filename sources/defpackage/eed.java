package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class eed extends s25 {
    public final ded F;

    public eed(Context context, Looper looper, df4 df4Var, ded dedVar, z25 z25Var, a35 a35Var) {
        super(68, df4Var, z25Var, a35Var, context, looper);
        dedVar = dedVar == null ? ded.c : dedVar;
        mob mobVar = new mob((byte) 9, false);
        mobVar.b = Boolean.FALSE;
        ded dedVar2 = ded.c;
        dedVar.getClass();
        mobVar.b = Boolean.valueOf(dedVar.a);
        mobVar.c = dedVar.b;
        mobVar.c = ydd.a();
        this.F = new ded(mobVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof ged) {
            return (ged) queryLocalInterface;
        }
        return new k9d(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        ded dedVar = this.F;
        dedVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", dedVar.a);
        bundle.putString("log_session_id", dedVar.b);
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
