package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class dv0 implements vpc {
    public final byte a;
    public final vw0 b;
    public final sw0 c;

    public dv0(vw0 vw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = sw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        yv0 yv0Var;
        String str;
        byte b = this.a;
        sw0 sw0Var = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                vw0Var.u(sw0Var, "emoji_status_access_requested", vw0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (yv0Var = vw0Var.c) != null) {
                    yv0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (vw0Var.c != null && bool.booleanValue()) {
                    vw0Var.c.w(bool2.booleanValue());
                }
                vw0Var.l0.i(new ev0(vw0Var, sw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    bq0 bq0Var = vw0Var.k0;
                    bq0Var.e = true;
                    bq0Var.i();
                }
                vw0Var.s(sw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    vw0Var.k0.e = true;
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
                    vw0Var.u(sw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    vw0Var.u(sw0Var, "emoji_status_set", null);
                    yv0 yv0Var2 = vw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.d(document);
                        return;
                    }
                    return;
                }
                vw0Var.u(sw0Var, "emoji_status_failed", vw0.x(str5, "error"));
                return;
        }
    }
}
