package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class iud extends oa5 {
    public final hud F;

    public iud(Context context, Looper looper, wk4 wk4Var, hud hudVar, wa5 wa5Var, xa5 xa5Var) {
        super(68, wk4Var, wa5Var, xa5Var, context, looper);
        hudVar = hudVar == null ? hud.c : hudVar;
        iga igaVar = new iga((byte) 17, false);
        igaVar.b = Boolean.FALSE;
        hud hudVar2 = hud.c;
        hudVar.getClass();
        igaVar.b = Boolean.valueOf(hudVar.a);
        igaVar.c = hudVar.b;
        igaVar.c = cud.a();
        this.F = new hud(igaVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof kud) {
            return (kud) queryLocalInterface;
        }
        return new kpd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        hud hudVar = this.F;
        hudVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", hudVar.a);
        bundle.putString("log_session_id", hudVar.b);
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
