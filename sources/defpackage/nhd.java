package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class nhd extends h55 {
    public final mhd F;

    public nhd(Context context, Looper looper, qg4 qg4Var, mhd mhdVar, n55 n55Var, o55 o55Var) {
        super(68, qg4Var, n55Var, o55Var, context, looper);
        mhdVar = mhdVar == null ? mhd.c : mhdVar;
        qec qecVar = new qec((byte) 10, false);
        qecVar.b = Boolean.FALSE;
        mhd mhdVar2 = mhd.c;
        mhdVar.getClass();
        qecVar.b = Boolean.valueOf(mhdVar.a);
        qecVar.c = mhdVar.b;
        qecVar.c = hhd.a();
        this.F = new mhd(qecVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof phd) {
            return (phd) queryLocalInterface;
        }
        return new tcd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        mhd mhdVar = this.F;
        mhdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", mhdVar.a);
        bundle.putString("log_session_id", mhdVar.b);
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
