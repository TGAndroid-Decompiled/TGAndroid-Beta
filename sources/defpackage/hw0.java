package defpackage;

import android.webkit.GeolocationPermissions;
public final class hw0 implements dw2 {
    public final byte a;
    public final nw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public hw0(nw0 nw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = nw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        nw0 nw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (bool.booleanValue()) {
                        hw0 hw0Var = new hw0(nw0Var, callback, str, (byte) 1);
                        boolean z = vw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, hw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    nw0Var.e.R.U = true;
                    return;
                }
                return;
        }
    }
}
