package defpackage;

import android.webkit.GeolocationPermissions;
public final class tw0 implements ov2 {
    public final byte a;
    public final zw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public tw0(zw0 zw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        zw0 zw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (bool.booleanValue()) {
                        tw0 tw0Var = new tw0(zw0Var, callback, str, (byte) 1);
                        boolean z = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, tw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    zw0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
