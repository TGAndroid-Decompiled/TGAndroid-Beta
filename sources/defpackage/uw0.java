package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class uw0 implements dyc {
    public final byte a;
    public final my0 b;
    public final jy0 c;

    public uw0(my0 my0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = jy0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        px0 px0Var;
        String str;
        byte b = this.a;
        jy0 jy0Var = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                my0Var.u(jy0Var, "emoji_status_access_requested", my0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (px0Var = my0Var.c) != null) {
                    px0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (my0Var.c != null && bool.booleanValue()) {
                    my0Var.c.w(bool2.booleanValue());
                }
                my0Var.o0.i(new vw0(my0Var, jy0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    tr0 tr0Var = my0Var.n0;
                    tr0Var.e = true;
                    tr0Var.i();
                }
                my0Var.s(jy0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    my0Var.n0.e = true;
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
                    my0Var.u(jy0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    my0Var.u(jy0Var, "emoji_status_set", null);
                    px0 px0Var2 = my0Var.c;
                    if (px0Var2 != null) {
                        px0Var2.d(document);
                        return;
                    }
                    return;
                }
                my0Var.u(jy0Var, "emoji_status_failed", my0.x(str5, "error"));
                return;
        }
    }
}
