package defpackage;

import android.webkit.PermissionRequest;
public final class hw0 implements au2 {
    public final byte a;
    public final pw0 b;
    public final PermissionRequest c;
    public final String d;

    public hw0(pw0 pw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        pw0 pw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (bool.booleanValue()) {
                        hw0 hw0Var = new hw0(pw0Var, permissionRequest, str, (byte) 2);
                        boolean z = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, hw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (pw0Var.a != null) {
                    pw0Var.a = null;
                    if (bool.booleanValue()) {
                        hw0 hw0Var2 = new hw0(pw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ww0.U0;
                        pw0Var.e.U.R(new String[]{"android.permission.CAMERA"}, hw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    pw0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    pw0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
