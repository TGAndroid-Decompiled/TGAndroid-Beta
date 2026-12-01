package defpackage;

import android.webkit.PermissionRequest;
public final class nv0 implements su2 {
    public final byte a;
    public final vv0 b;
    public final PermissionRequest c;
    public final String d;

    public nv0(vv0 vv0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        vv0 vv0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (bool.booleanValue()) {
                        nv0 nv0Var = new nv0(vv0Var, permissionRequest, str, (byte) 2);
                        boolean z = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, nv0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (vv0Var.a != null) {
                    vv0Var.a = null;
                    if (bool.booleanValue()) {
                        nv0 nv0Var2 = new nv0(vv0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = cw0.R0;
                        vv0Var.e.R.R(new String[]{"android.permission.CAMERA"}, nv0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    vv0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    vv0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
