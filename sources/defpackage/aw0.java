package defpackage;

import android.webkit.PermissionRequest;
public final class aw0 implements lv2 {
    public final byte a;
    public final iw0 b;
    public final PermissionRequest c;
    public final String d;

    public aw0(iw0 iw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = iw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        iw0 iw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (bool.booleanValue()) {
                        aw0 aw0Var = new aw0(iw0Var, permissionRequest, str, (byte) 2);
                        boolean z = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, aw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (iw0Var.a != null) {
                    iw0Var.a = null;
                    if (bool.booleanValue()) {
                        aw0 aw0Var2 = new aw0(iw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = pw0.R0;
                        iw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, aw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    iw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    iw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
