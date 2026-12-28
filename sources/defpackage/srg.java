package defpackage;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
public abstract class srg {
    public static void a(HashMap hashMap) {
        if (!hashMap.isEmpty()) {
            return;
        }
        try {
            InputStream open = a.b.getAssets().open("currencies.json");
            String str = t7f.a;
            JSONObject jSONObject = new JSONObject(new String(c71.b(open), am1.a));
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, Integer.valueOf(jSONObject.optJSONObject(next).optInt("exp")));
            }
            open.close();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public static m8c b(String str) {
        tg4.b("BillingUtilities.getPurpose " + str);
        SerializedData serializedData = new SerializedData(Utilities.w(str));
        gk0 a = gk0.a(serializedData.readInt32(true), serializedData);
        serializedData.cleanup();
        if (a.c != null) {
            tg4.b("BillingUtilities.getPurpose: got purpose from received obfuscated profile id");
            return a.c;
        }
        SerializedData serializedData2 = new SerializedData(8);
        serializedData2.writeInt64(a.b);
        String f = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        tg4.b("BillingUtilities.getPurpose: searching purpose under ".concat(f));
        String string = a.b.getSharedPreferences("purchases", 0).getString(f, null);
        if (string != null) {
            tg4.b("BillingUtilities.getPurpose: got {" + string + "} under " + f);
            SerializedData serializedData3 = new SerializedData(Utilities.w(string));
            gk0 a2 = gk0.a(serializedData3.readInt32(true), serializedData3);
            serializedData3.cleanup();
            return a2.c;
        }
        tg4.b("BillingUtilities.getPurpose: purpose under " + f + " not found");
        fn4.g(ss6.o("no purpose under ", f, " found :("));
        return null;
    }
}
