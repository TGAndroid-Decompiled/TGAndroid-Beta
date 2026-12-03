package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
public final class eu8 {
    public final ArrayList a;

    public eu8(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new du8(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    public eu8(ArrayList arrayList) {
        this.a = arrayList;
    }
}
