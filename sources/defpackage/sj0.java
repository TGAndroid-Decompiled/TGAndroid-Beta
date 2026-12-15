package defpackage;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class sj0 {
    public static void a(HashMap hashMap) {
        if (!hashMap.isEmpty()) {
            return;
        }
        try {
            InputStream open = a.b.getAssets().open("currencies.json");
            String str = smc.a;
            JSONObject jSONObject = new JSONObject(new String(v61.b(open), xl1.a));
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, Integer.valueOf(jSONObject.optJSONObject(next).optInt("exp")));
            }
            open.close();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public static TLRPC.InputStorePaymentPurpose b(String str) {
        cg4.b("BillingUtilities.getPurpose " + str);
        SerializedData serializedData = new SerializedData(Utilities.v(str));
        rj0 a = rj0.a(serializedData.readInt32(true), serializedData);
        serializedData.cleanup();
        if (a.c != null) {
            cg4.b("BillingUtilities.getPurpose: got purpose from received obfuscated profile id");
            return a.c;
        }
        SerializedData serializedData2 = new SerializedData(8);
        serializedData2.writeInt64(a.b);
        String f = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        cg4.b("BillingUtilities.getPurpose: searching purpose under ".concat(f));
        String string = a.b.getSharedPreferences("purchases", 0).getString(f, null);
        if (string != null) {
            cg4.b("BillingUtilities.getPurpose: got {" + string + "} under " + f);
            SerializedData serializedData3 = new SerializedData(Utilities.v(string));
            rj0 a2 = rj0.a(serializedData3.readInt32(true), serializedData3);
            serializedData3.cleanup();
            return a2.c;
        }
        cg4.b("BillingUtilities.getPurpose: purpose under " + f + " not found");
        lm4.j(jo4.x("no purpose under ", f, " found :("));
        return null;
    }
}
