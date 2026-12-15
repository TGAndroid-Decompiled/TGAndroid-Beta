package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class gmd extends y55 {
    public final Context F;

    public gmd(gh4 gh4Var, f65 f65Var, g65 g65Var, Context context, Looper looper) {
        super(45, gh4Var, f65Var, g65Var, context, looper);
        this.F = context;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        if (queryLocalInterface instanceof xre) {
            return (xre) queryLocalInterface;
        }
        return new xre(iBinder);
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
