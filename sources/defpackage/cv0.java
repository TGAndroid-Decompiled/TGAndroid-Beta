package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class cv0 implements fkc {
    public final byte a;
    public final uw0 b;
    public final sw0 c;

    public cv0(uw0 uw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = sw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        yv0 yv0Var;
        String str;
        byte b = this.a;
        sw0 sw0Var = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                uw0Var.u(sw0Var, "emoji_status_access_requested", uw0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (yv0Var = uw0Var.c) != null) {
                    yv0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (uw0Var.c != null && bool.booleanValue()) {
                    uw0Var.c.w(bool2.booleanValue());
                }
                uw0Var.l0.i(new dv0(uw0Var, sw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    xp0 xp0Var = uw0Var.k0;
                    xp0Var.e = true;
                    xp0Var.i();
                }
                uw0Var.s(sw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    uw0Var.k0.e = true;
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
                    uw0Var.u(sw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    uw0Var.u(sw0Var, "emoji_status_set", null);
                    yv0 yv0Var2 = uw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.d(document);
                        return;
                    }
                    return;
                }
                uw0Var.u(sw0Var, "emoji_status_failed", uw0.x(str5, "error"));
                return;
        }
    }
}
