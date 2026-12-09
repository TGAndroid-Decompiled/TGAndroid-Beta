package defpackage;

import android.webkit.PermissionRequest;
public final class kw0 implements vv2 {
    public final byte a;
    public final sw0 b;
    public final PermissionRequest c;
    public final String d;

    public kw0(sw0 sw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = sw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        sw0 sw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (bool.booleanValue()) {
                        kw0 kw0Var = new kw0(sw0Var, permissionRequest, str, (byte) 2);
                        boolean z = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, kw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (sw0Var.a != null) {
                    sw0Var.a = null;
                    if (bool.booleanValue()) {
                        kw0 kw0Var2 = new kw0(sw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = zw0.R0;
                        sw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, kw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    sw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    sw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
