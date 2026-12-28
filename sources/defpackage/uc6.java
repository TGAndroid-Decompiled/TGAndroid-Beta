package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class uc6 implements w7f {
    public final byte a;
    public final zc6 b;
    public final String c;

    public uc6(zc6 zc6Var, String str, byte b) {
        this.a = b;
        this.b = zc6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                o3d o3dVar = (o3d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                zc6Var.c();
                if (o3dVar != null) {
                    zc6Var.v(new PasskeysActivity(o3dVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        zc6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                oc5 oc5Var = (oc5) obj;
                String str2 = (String) obj2;
                zc6Var.c();
                if (oc5Var == null) {
                    if (str2 == null) {
                        str2 = ki6.M0(2131742351, null);
                    }
                    u41.c0(str2);
                    return;
                }
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    sc5.D(T.getContext(), zc6Var.b, oc5Var, null, T.getResourceProvider(), null, new tc6(zc6Var, str, (byte) 2));
                    return;
                }
                return;
        }
    }
}
