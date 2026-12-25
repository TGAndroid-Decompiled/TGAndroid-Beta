package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class tw0 implements vwc {
    public final byte a;
    public final ly0 b;
    public final iy0 c;

    public tw0(ly0 ly0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = iy0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ox0 ox0Var;
        String str;
        byte b = this.a;
        iy0 iy0Var = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                ly0Var.u(iy0Var, "emoji_status_access_requested", ly0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (ox0Var = ly0Var.c) != null) {
                    ox0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ly0Var.c != null && bool.booleanValue()) {
                    ly0Var.c.w(bool2.booleanValue());
                }
                ly0Var.o0.i(new uw0(ly0Var, iy0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    sr0 sr0Var = ly0Var.n0;
                    sr0Var.e = true;
                    sr0Var.i();
                }
                ly0Var.s(iy0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    ly0Var.n0.e = true;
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
                    ly0Var.u(iy0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    ly0Var.u(iy0Var, "emoji_status_set", null);
                    ox0 ox0Var2 = ly0Var.c;
                    if (ox0Var2 != null) {
                        ox0Var2.d(document);
                        return;
                    }
                    return;
                }
                ly0Var.u(iy0Var, "emoji_status_failed", ly0.x(str5, "error"));
                return;
        }
    }
}
