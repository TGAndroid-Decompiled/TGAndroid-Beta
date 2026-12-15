package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
public final class fnf extends y55 {
    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        if (queryLocalInterface instanceof gsf) {
            return (gsf) queryLocalInterface;
        }
        return new gsf(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override
    public final xb4[] f() {
        return new xb4[]{xtd.b, xtd.a};
    }

    @Override
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override
    public final int i() {
        return 13000000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override
    public final boolean x() {
        return true;
    }
}
