package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ax3 {
    public static final ax3 c;
    public final vr5 a;
    public final vr5 b;

    static {
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        c = new ax3(wd9Var, wd9Var);
    }

    public ax3(List list, List list2) {
        this.a = vr5.q(list);
        this.b = vr5.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        vr5 vr5Var = this.a;
        boolean isEmpty = vr5Var.isEmpty();
        vr5 vr5Var2 = this.b;
        if (isEmpty && vr5Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < vr5Var.size(); i++) {
            jSONArray.put(((l40) vr5Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < vr5Var2.size(); i2++) {
                jSONArray2.put(((zw3) vr5Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            log.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
