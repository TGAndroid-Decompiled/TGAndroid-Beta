package defpackage;

import android.webkit.GeolocationPermissions;
public final class lw0 implements fw2 {
    public final byte a;
    public final rw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public lw0(rw0 rw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = rw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        rw0 rw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (bool.booleanValue()) {
                        lw0 lw0Var = new lw0(rw0Var, callback, str, (byte) 1);
                        boolean z = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, lw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    rw0Var.e.R.U = true;
                    return;
                }
                return;
        }
    }
}
