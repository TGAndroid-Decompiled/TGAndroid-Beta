package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class k6g extends p75 {
    public final j6g F;

    public k6g(Context context, Looper looper, ai4 ai4Var, j6g j6gVar, w75 w75Var, x75 x75Var) {
        super(68, ai4Var, w75Var, x75Var, context, looper);
        j6gVar = j6gVar == null ? j6g.c : j6gVar;
        cj9 cj9Var = new cj9((byte) 21);
        cj9Var.b = Boolean.FALSE;
        j6g j6gVar2 = j6g.c;
        j6gVar.getClass();
        cj9Var.b = Boolean.valueOf(j6gVar.a);
        cj9Var.c = j6gVar.b;
        cj9Var.c = e6g.a();
        this.F = new j6g(cj9Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof m6g) {
            return (m6g) queryLocalInterface;
        }
        return new o1g(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        j6g j6gVar = this.F;
        j6gVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", j6gVar.a);
        bundle.putString("log_session_id", j6gVar.b);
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
