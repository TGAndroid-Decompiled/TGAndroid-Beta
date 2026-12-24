package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class cnd extends k65 {
    public final bnd F;

    public cnd(Context context, Looper looper, eh4 eh4Var, bnd bndVar, q65 q65Var, r65 r65Var) {
        super(68, eh4Var, q65Var, r65Var, context, looper);
        bndVar = bndVar == null ? bnd.c : bndVar;
        zob zobVar = new zob((byte) 12, false);
        zobVar.b = Boolean.FALSE;
        bnd bndVar2 = bnd.c;
        bndVar.getClass();
        zobVar.b = Boolean.valueOf(bndVar.a);
        zobVar.c = bndVar.b;
        zobVar.c = wmd.a();
        this.F = new bnd(zobVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof end) {
            return (end) queryLocalInterface;
        }
        return new iid(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        bnd bndVar = this.F;
        bndVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", bndVar.a);
        bundle.putString("log_session_id", bndVar.b);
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
