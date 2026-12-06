package defpackage;

import android.webkit.PermissionRequest;
public final class fw0 implements pv2 {
    public final byte a;
    public final nw0 b;
    public final PermissionRequest c;
    public final String d;

    public fw0(nw0 nw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = nw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        nw0 nw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (bool.booleanValue()) {
                        fw0 fw0Var = new fw0(nw0Var, permissionRequest, str, (byte) 2);
                        boolean z = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, fw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (nw0Var.a != null) {
                    nw0Var.a = null;
                    if (bool.booleanValue()) {
                        fw0 fw0Var2 = new fw0(nw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = uw0.R0;
                        nw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, fw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    nw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    nw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
