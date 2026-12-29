package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class eag extends q75 {
    public final dag F;

    public eag(Context context, Looper looper, bi4 bi4Var, dag dagVar, x75 x75Var, y75 y75Var) {
        super(68, bi4Var, x75Var, y75Var, context, looper);
        dagVar = dagVar == null ? dag.c : dagVar;
        uk9 uk9Var = new uk9((byte) 21, false);
        uk9Var.b = Boolean.FALSE;
        dag dagVar2 = dag.c;
        dagVar.getClass();
        uk9Var.b = Boolean.valueOf(dagVar.a);
        uk9Var.c = dagVar.b;
        uk9Var.c = y9g.a();
        this.F = new dag(uk9Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof gag) {
            return (gag) queryLocalInterface;
        }
        return new i5g(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        dag dagVar = this.F;
        dagVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", dagVar.a);
        bundle.putString("log_session_id", dagVar.b);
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
