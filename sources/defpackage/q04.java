package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class q04 {
    public static final q04 c;
    public final uz5 a;
    public final uz5 b;

    static {
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        c = new q04(hp9Var, hp9Var);
    }

    public q04(List list, List list2) {
        this.a = uz5.q(list);
        this.b = uz5.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        uz5 uz5Var = this.a;
        boolean isEmpty = uz5Var.isEmpty();
        uz5 uz5Var2 = this.b;
        if (isEmpty && uz5Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < uz5Var.size(); i++) {
            jSONArray.put(((g40) uz5Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < uz5Var2.size(); i2++) {
                jSONArray2.put(((p04) uz5Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            v0e.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
