package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ky3 {
    public static final pv5 e = pv5.p(2, 1, 2);
    public final oh9 a;
    public final pv5 b;
    public final boolean c;
    public final boolean d;

    public ky3(v37 v37Var) {
        oh9 g = ((bv5) v37Var.b).g();
        this.a = g;
        boolean z = true;
        evh.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        pv5 pv5Var = (pv5) v37Var.c;
        if (pv5Var.contains(-2)) {
            if (jy3.d(((jy3) g.get(0)).a) && !pv5Var.contains(1) && !pv5Var.contains(2)) {
                z = false;
            }
            evh.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = pv5Var;
        this.c = pv5Var.contains(1);
        this.d = pv5Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                return false;
            }
            if (jy3.d(((jy3) oh9Var.get(i)).a)) {
                return true;
            }
            i++;
        }
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            while (true) {
                oh9 oh9Var = this.a;
                if (i < oh9Var.d) {
                    jSONArray.put(((jy3) oh9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            cdg.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
