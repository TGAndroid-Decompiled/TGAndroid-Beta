package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ry3 {
    public static final ry3 c;
    public final fv5 a;
    public final fv5 b;

    static {
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        c = new ry3(gj9Var, gj9Var);
    }

    public ry3(List list, List list2) {
        this.a = fv5.q(list);
        this.b = fv5.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        fv5 fv5Var = this.a;
        boolean isEmpty = fv5Var.isEmpty();
        fv5 fv5Var2 = this.b;
        if (isEmpty && fv5Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < fv5Var.size(); i++) {
            jSONArray.put(((q40) fv5Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < fv5Var2.size(); i2++) {
                jSONArray2.put(((qy3) fv5Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            tgg.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
