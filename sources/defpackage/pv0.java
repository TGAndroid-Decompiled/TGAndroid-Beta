package defpackage;

import android.webkit.GeolocationPermissions;
public final class pv0 implements su2 {
    public final byte a;
    public final vv0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public pv0(vv0 vv0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        vv0 vv0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (bool.booleanValue()) {
                        pv0 pv0Var = new pv0(vv0Var, callback, str, (byte) 1);
                        boolean z = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, pv0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    vv0Var.e.R.U = true;
                    return;
                }
                return;
        }
    }
}
