package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class hv0 implements zkc {
    public final byte a;
    public final zw0 b;
    public final xw0 c;

    public hv0(zw0 zw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = xw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        dw0 dw0Var;
        String str;
        byte b = this.a;
        xw0 xw0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                zw0Var.u(xw0Var, "emoji_status_access_requested", zw0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (dw0Var = zw0Var.c) != null) {
                    dw0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (zw0Var.c != null && bool.booleanValue()) {
                    zw0Var.c.w(bool2.booleanValue());
                }
                zw0Var.l0.i(new iv0(zw0Var, xw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    cq0 cq0Var = zw0Var.k0;
                    cq0Var.e = true;
                    cq0Var.i();
                }
                zw0Var.s(xw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    zw0Var.k0.e = true;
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
                    zw0Var.u(xw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    zw0Var.u(xw0Var, "emoji_status_set", null);
                    dw0 dw0Var2 = zw0Var.c;
                    if (dw0Var2 != null) {
                        dw0Var2.d(document);
                        return;
                    }
                    return;
                }
                zw0Var.u(xw0Var, "emoji_status_failed", zw0.x(str5, "error"));
                return;
        }
    }
}
