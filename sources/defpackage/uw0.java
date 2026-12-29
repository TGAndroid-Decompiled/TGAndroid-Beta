package defpackage;

import android.webkit.GeolocationPermissions;
public final class uw0 implements pv2 {
    public final byte a;
    public final ax0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public uw0(ax0 ax0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = ax0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        ax0 ax0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ax0Var.a != null) {
                    ax0Var.a = null;
                    if (bool.booleanValue()) {
                        uw0 uw0Var = new uw0(ax0Var, callback, str, (byte) 1);
                        boolean z = hx0.U0;
                        ax0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, uw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    ax0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
