package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class cgf extends sb5 {
    public final bgf F;

    public cgf(Context context, Looper looper, tl4 tl4Var, bgf bgfVar, yb5 yb5Var, zb5 zb5Var) {
        super(68, tl4Var, yb5Var, zb5Var, context, looper);
        bgfVar = bgfVar == null ? bgf.c : bgfVar;
        l8b l8bVar = new l8b((byte) 14, false);
        l8bVar.b = Boolean.FALSE;
        bgf bgfVar2 = bgf.c;
        bgfVar.getClass();
        l8bVar.b = Boolean.valueOf(bgfVar.a);
        l8bVar.c = bgfVar.b;
        l8bVar.c = wff.a();
        this.F = new bgf(l8bVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof egf) {
            return (egf) queryLocalInterface;
        }
        return new ebf(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        bgf bgfVar = this.F;
        bgfVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", bgfVar.a);
        bundle.putString("log_session_id", bgfVar.b);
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
