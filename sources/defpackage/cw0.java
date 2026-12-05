package defpackage;

import android.webkit.GeolocationPermissions;
public final class cw0 implements lv2 {
    public final byte a;
    public final iw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public cw0(iw0 iw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = iw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        iw0 iw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (bool.booleanValue()) {
                        cw0 cw0Var = new cw0(iw0Var, callback, str, (byte) 1);
                        boolean z = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, cw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    iw0Var.e.R.U = true;
                    return;
                }
                return;
        }
    }
}
