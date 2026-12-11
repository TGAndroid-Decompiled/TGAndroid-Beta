package defpackage;

import android.webkit.PermissionRequest;
public final class jw0 implements tv2 {
    public final byte a;
    public final rw0 b;
    public final PermissionRequest c;
    public final String d;

    public jw0(rw0 rw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = rw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        rw0 rw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (bool.booleanValue()) {
                        jw0 jw0Var = new jw0(rw0Var, permissionRequest, str, (byte) 2);
                        boolean z = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, jw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (rw0Var.a != null) {
                    rw0Var.a = null;
                    if (bool.booleanValue()) {
                        jw0 jw0Var2 = new jw0(rw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = zw0.R0;
                        rw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, jw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    rw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    rw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
