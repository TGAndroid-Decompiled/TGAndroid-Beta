package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ied extends s25 {
    public final hed F;

    public ied(Context context, Looper looper, df4 df4Var, hed hedVar, z25 z25Var, a35 a35Var) {
        super(68, df4Var, z25Var, a35Var, context, looper);
        hedVar = hedVar == null ? hed.c : hedVar;
        qob qobVar = new qob((byte) 9, false);
        qobVar.b = Boolean.FALSE;
        hed hedVar2 = hed.c;
        hedVar.getClass();
        qobVar.b = Boolean.valueOf(hedVar.a);
        qobVar.c = hedVar.b;
        qobVar.c = ced.a();
        this.F = new hed(qobVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof ked) {
            return (ked) queryLocalInterface;
        }
        return new o9d(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        hed hedVar = this.F;
        hedVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", hedVar.a);
        bundle.putString("log_session_id", hedVar.b);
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
