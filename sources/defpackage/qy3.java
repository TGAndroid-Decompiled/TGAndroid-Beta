package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class qy3 {
    public static final qy3 c;
    public final dv5 a;
    public final dv5 b;

    static {
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        c = new qy3(oh9Var, oh9Var);
    }

    public qy3(List list, List list2) {
        this.a = dv5.q(list);
        this.b = dv5.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        dv5 dv5Var = this.a;
        boolean isEmpty = dv5Var.isEmpty();
        dv5 dv5Var2 = this.b;
        if (isEmpty && dv5Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < dv5Var.size(); i++) {
            jSONArray.put(((q40) dv5Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < dv5Var2.size(); i2++) {
                jSONArray2.put(((py3) dv5Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            cdg.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
