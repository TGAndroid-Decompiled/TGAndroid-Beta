package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class fdd extends v15 {
    public final edd F;

    public fdd(Context context, Looper looper, ie4 ie4Var, edd eddVar, b25 b25Var, c25 c25Var) {
        super(68, ie4Var, b25Var, c25Var, context, looper);
        eddVar = eddVar == null ? edd.c : eddVar;
        ylc ylcVar = new ylc((byte) 7, false);
        ylcVar.b = Boolean.FALSE;
        edd eddVar2 = edd.c;
        eddVar.getClass();
        ylcVar.b = Boolean.valueOf(eddVar.a);
        ylcVar.c = eddVar.b;
        ylcVar.c = zcd.a();
        this.F = new edd(ylcVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof hdd) {
            return (hdd) queryLocalInterface;
        }
        return new k8d(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        edd eddVar = this.F;
        eddVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", eddVar.a);
        bundle.putString("log_session_id", eddVar.b);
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
