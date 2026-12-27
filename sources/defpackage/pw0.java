package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class pw0 implements jhe {
    public final byte a;
    public final hy0 b;
    public final ey0 c;

    public pw0(hy0 hy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        kx0 kx0Var;
        String str;
        byte b = this.a;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                hy0Var.u(ey0Var, "emoji_status_access_requested", hy0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (kx0Var = hy0Var.c) != null) {
                    kx0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (hy0Var.c != null && bool.booleanValue()) {
                    hy0Var.c.w(bool2.booleanValue());
                }
                hy0Var.o0.i(new qw0(hy0Var, ey0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    or0 or0Var = hy0Var.n0;
                    or0Var.e = true;
                    or0Var.i();
                }
                hy0Var.s(ey0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    hy0Var.n0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (bool3.booleanValue()) {
                        str = "authorized";
                    } else {
                        str = "failed";
                    }
                    jSONObject.put("status", str);
                    jSONObject.put("token", str4);
                    hy0Var.u(ey0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    hy0Var.u(ey0Var, "emoji_status_set", null);
                    kx0 kx0Var2 = hy0Var.c;
                    if (kx0Var2 != null) {
                        kx0Var2.d(document);
                        return;
                    }
                    return;
                }
                hy0Var.u(ey0Var, "emoji_status_failed", hy0.x(str5, "error"));
                return;
        }
    }
}
