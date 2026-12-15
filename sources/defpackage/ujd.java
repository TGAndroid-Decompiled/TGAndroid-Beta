package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ujd extends b65 {
    public final tjd F;

    public ujd(Context context, Looper looper, hh4 hh4Var, tjd tjdVar, i65 i65Var, j65 j65Var) {
        super(68, hh4Var, i65Var, j65Var, context, looper);
        tjdVar = tjdVar == null ? tjd.c : tjdVar;
        ugc ugcVar = new ugc((byte) 10, false);
        ugcVar.b = Boolean.FALSE;
        tjd tjdVar2 = tjd.c;
        tjdVar.getClass();
        ugcVar.b = Boolean.valueOf(tjdVar.a);
        ugcVar.c = tjdVar.b;
        ugcVar.c = ojd.a();
        this.F = new tjd(ugcVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof wjd) {
            return (wjd) queryLocalInterface;
        }
        return new yed(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        tjd tjdVar = this.F;
        tjdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", tjdVar.a);
        bundle.putString("log_session_id", tjdVar.b);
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
