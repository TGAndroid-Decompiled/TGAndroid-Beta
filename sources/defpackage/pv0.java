package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class pv0 implements nbf {
    public final byte a;
    public final hx0 b;
    public final fx0 c;

    public pv0(hx0 hx0Var, fx0 fx0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = fx0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        lw0 lw0Var;
        String str;
        byte b = this.a;
        fx0 fx0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                hx0Var.u(fx0Var, "emoji_status_access_requested", hx0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (lw0Var = hx0Var.c) != null) {
                    lw0Var.g();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (hx0Var.c != null && bool.booleanValue()) {
                    hx0Var.c.u0(bool2.booleanValue());
                }
                hx0Var.o0.i(new qv0(hx0Var, fx0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    qq0 qq0Var = hx0Var.n0;
                    qq0Var.e = true;
                    qq0Var.i();
                }
                hx0Var.s(fx0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    hx0Var.n0.e = true;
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
                    hx0Var.u(fx0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    hx0Var.u(fx0Var, "emoji_status_set", null);
                    lw0 lw0Var2 = hx0Var.c;
                    if (lw0Var2 != null) {
                        lw0Var2.m(document);
                        return;
                    }
                    return;
                }
                hx0Var.u(fx0Var, "emoji_status_failed", hx0.x(str5, "error"));
                return;
        }
    }
}
