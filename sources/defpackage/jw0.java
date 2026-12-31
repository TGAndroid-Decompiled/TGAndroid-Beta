package defpackage;

import android.webkit.GeolocationPermissions;
public final class jw0 implements au2 {
    public final byte a;
    public final pw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public jw0(pw0 pw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        pw0 pw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (bool.booleanValue()) {
                        jw0 jw0Var = new jw0(pw0Var, callback, str, (byte) 1);
                        boolean z = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, jw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    pw0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
