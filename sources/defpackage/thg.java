package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class thg extends w45 {
    public final shg F;

    public thg(Context context, Looper looper, xf4 xf4Var, shg shgVar, c55 c55Var, d55 d55Var) {
        super(68, xf4Var, c55Var, d55Var, context, looper);
        shgVar = shgVar == null ? shg.c : shgVar;
        k49 k49Var = new k49((byte) 26);
        k49Var.c = Boolean.FALSE;
        shg shgVar2 = shg.c;
        shgVar.getClass();
        k49Var.c = Boolean.valueOf(shgVar.a);
        k49Var.b = shgVar.b;
        k49Var.b = nhg.a();
        this.F = new shg(k49Var);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof vhg) {
            return (vhg) queryLocalInterface;
        }
        return new ycg(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        shg shgVar = this.F;
        shgVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", shgVar.a);
        bundle.putString("log_session_id", shgVar.b);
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
