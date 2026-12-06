package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class chd extends c45 {
    public final bhd F;

    public chd(Context context, Looper looper, ng4 ng4Var, bhd bhdVar, j45 j45Var, k45 k45Var) {
        super(68, ng4Var, j45Var, k45Var, context, looper);
        bhdVar = bhdVar == null ? bhd.c : bhdVar;
        bec becVar = new bec((byte) 10, false);
        becVar.b = Boolean.FALSE;
        bhd bhdVar2 = bhd.c;
        bhdVar.getClass();
        becVar.b = Boolean.valueOf(bhdVar.a);
        becVar.c = bhdVar.b;
        becVar.c = wgd.a();
        this.F = new bhd(becVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof ehd) {
            return (ehd) queryLocalInterface;
        }
        return new hcd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        bhd bhdVar = this.F;
        bhdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", bhdVar.a);
        bundle.putString("log_session_id", bhdVar.b);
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
