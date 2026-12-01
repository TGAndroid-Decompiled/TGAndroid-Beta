package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class ku0 implements lhc {
    public final byte a;
    public final cw0 b;
    public final aw0 c;

    public ku0(cw0 cw0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        gv0 gv0Var;
        String str;
        byte b = this.a;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                cw0Var.u(aw0Var, "emoji_status_access_requested", cw0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (gv0Var = cw0Var.c) != null) {
                    gv0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (cw0Var.c != null && bool.booleanValue()) {
                    cw0Var.c.w(bool2.booleanValue());
                }
                cw0Var.l0.i(new lu0(cw0Var, aw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    fp0 fp0Var = cw0Var.k0;
                    fp0Var.e = true;
                    fp0Var.i();
                }
                cw0Var.s(aw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    cw0Var.k0.e = true;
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
                    cw0Var.u(aw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    cw0Var.u(aw0Var, "emoji_status_set", null);
                    gv0 gv0Var2 = cw0Var.c;
                    if (gv0Var2 != null) {
                        gv0Var2.d(document);
                        return;
                    }
                    return;
                }
                cw0Var.u(aw0Var, "emoji_status_failed", cw0.x(str5, "error"));
                return;
        }
    }
}
