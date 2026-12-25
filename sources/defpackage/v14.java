package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class v14 {
    public static final v14 c;
    public final x06 a;
    public final x06 b;

    static {
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        c = new v14(zp9Var, zp9Var);
    }

    public v14(List list, List list2) {
        this.a = x06.q(list);
        this.b = x06.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        x06 x06Var = this.a;
        boolean isEmpty = x06Var.isEmpty();
        x06 x06Var2 = this.b;
        if (isEmpty && x06Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < x06Var.size(); i++) {
            jSONArray.put(((h50) x06Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < x06Var2.size(); i2++) {
                jSONArray2.put(((u14) x06Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            b2e.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
