package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class hjd extends w55 {
    public final gjd F;

    public hjd(Context context, Looper looper, eh4 eh4Var, gjd gjdVar, d65 d65Var, e65 e65Var) {
        super(68, eh4Var, d65Var, e65Var, context, looper);
        gjdVar = gjdVar == null ? gjd.c : gjdVar;
        bza bzaVar = new bza((byte) 13, false);
        bzaVar.b = Boolean.FALSE;
        gjd gjdVar2 = gjd.c;
        gjdVar.getClass();
        bzaVar.b = Boolean.valueOf(gjdVar.a);
        bzaVar.c = gjdVar.b;
        bzaVar.c = bjd.a();
        this.F = new gjd(bzaVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof jjd) {
            return (jjd) queryLocalInterface;
        }
        return new led(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        gjd gjdVar = this.F;
        gjdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gjdVar.a);
        bundle.putString("log_session_id", gjdVar.b);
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
