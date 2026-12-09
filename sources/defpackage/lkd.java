package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class lkd extends h55 {
    public final Context F;

    public lkd(rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(45, rg4Var, n55Var, o55Var, context, looper);
        this.F = context;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        if (queryLocalInterface instanceof cqe) {
            return (cqe) queryLocalInterface;
        }
        return new cqe(iBinder);
    }

    @Override
    public final int i() {
        return 12200000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override
    public final boolean x() {
        return true;
    }
}
