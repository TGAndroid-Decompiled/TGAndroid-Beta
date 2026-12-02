package defpackage;

import android.webkit.GeolocationPermissions;
public final class bw0 implements lv2 {
    public final byte a;
    public final hw0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public bw0(hw0 hw0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = hw0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        hw0 hw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (bool.booleanValue()) {
                        bw0 bw0Var = new bw0(hw0Var, callback, str, (byte) 1);
                        boolean z = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, bw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    hw0Var.e.R.U = true;
                    return;
                }
                return;
        }
    }
}
