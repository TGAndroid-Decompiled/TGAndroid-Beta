package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class fbd extends a15 {
    public final Bundle F;

    public fbd(h15 h15Var, i15 i15Var, f0c f0cVar, Context context, Looper looper) {
        super(212, h15Var, i15Var, f0cVar, context, looper);
        this.F = new Bundle();
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        if (queryLocalInterface instanceof zbd) {
            return (zbd) queryLocalInterface;
        }
        return new s6d(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override
    public final j94[] f() {
        return old.b;
    }

    @Override
    public final Bundle h() {
        return this.F;
    }

    @Override
    public final int i() {
        return 17895000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean x() {
        return true;
    }
}
