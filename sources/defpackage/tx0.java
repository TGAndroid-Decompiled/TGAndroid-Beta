package defpackage;

import android.webkit.GeolocationPermissions;
public final class tx0 implements gy2 {
    public final byte a;
    public final zx0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public tx0(zx0 zx0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = zx0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        zx0 zx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (bool.booleanValue()) {
                        tx0 tx0Var = new tx0(zx0Var, callback, str, (byte) 1);
                        boolean z = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, tx0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    zx0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
