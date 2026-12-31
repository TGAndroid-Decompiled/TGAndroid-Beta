package defpackage;

import org.json.JSONObject;
import org.telegram.ui.m;
public final class dj7 extends JSONObject {
    public dj7(m mVar, byte b) {
        switch (b) {
            case 4:
                put("type", "PAYMENT_GATEWAY");
                Object obj = mVar.Q0;
                if (obj != null) {
                    put("parameters", obj);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("gateway", "stripe");
                jSONObject.put("stripe:publishableKey", mVar.n0);
                jSONObject.put("stripe:version", "3.5.0");
                put("parameters", jSONObject);
                return;
            default:
                put("type", "DIRECT");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("protocolVersion", "ECv2");
                jSONObject2.put("publicKey", mVar.O0);
                put("parameters", jSONObject2);
                return;
        }
    }
}
