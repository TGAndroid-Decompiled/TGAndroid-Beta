package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class ev0 implements rjf {
    public final byte a;
    public final ww0 b;
    public final uw0 c;

    public ev0(ww0 ww0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = uw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        aw0 aw0Var;
        String str;
        byte b = this.a;
        uw0 uw0Var = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                ww0Var.u(uw0Var, "emoji_status_access_requested", ww0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (aw0Var = ww0Var.c) != null) {
                    aw0Var.c();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ww0Var.c != null && bool.booleanValue()) {
                    ww0Var.c.T(bool2.booleanValue());
                }
                ww0Var.o0.i(new fv0(ww0Var, uw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    iq0 iq0Var = ww0Var.n0;
                    iq0Var.e = true;
                    iq0Var.i();
                }
                ww0Var.s(uw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    ww0Var.n0.e = true;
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
                    ww0Var.u(uw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    ww0Var.u(uw0Var, "emoji_status_set", null);
                    aw0 aw0Var2 = ww0Var.c;
                    if (aw0Var2 != null) {
                        aw0Var2.l(document);
                        return;
                    }
                    return;
                }
                ww0Var.u(uw0Var, "emoji_status_failed", ww0.x(str5, "error"));
                return;
        }
    }
}
