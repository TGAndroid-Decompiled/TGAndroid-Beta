package defpackage;

import android.webkit.PermissionRequest;
public final class rw0 implements ov2 {
    public final byte a;
    public final zw0 b;
    public final PermissionRequest c;
    public final String d;

    public rw0(zw0 zw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        zw0 zw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (bool.booleanValue()) {
                        rw0 rw0Var = new rw0(zw0Var, permissionRequest, str, (byte) 2);
                        boolean z = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, rw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (zw0Var.a != null) {
                    zw0Var.a = null;
                    if (bool.booleanValue()) {
                        rw0 rw0Var2 = new rw0(zw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = hx0.U0;
                        zw0Var.e.U.R(new String[]{"android.permission.CAMERA"}, rw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    zw0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    zw0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
