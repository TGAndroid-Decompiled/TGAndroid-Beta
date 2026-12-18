package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class k04 {
    public static final g06 e = g06.p(2, 1, 2);
    public final hp9 a;
    public final g06 b;
    public final boolean c;
    public final boolean d;

    public k04(o97 o97Var) {
        hp9 g = ((sz5) o97Var.a).g();
        this.a = g;
        boolean z = true;
        nif.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        g06 g06Var = (g06) o97Var.b;
        if (g06Var.contains(-2)) {
            if (j04.d(((j04) g.get(0)).a) && !g06Var.contains(1) && !g06Var.contains(2)) {
                z = false;
            }
            nif.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = g06Var;
        this.c = g06Var.contains(1);
        this.d = g06Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            hp9 hp9Var = this.a;
            if (i >= hp9Var.d) {
                return false;
            }
            if (j04.d(((j04) hp9Var.get(i)).a)) {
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
                hp9 hp9Var = this.a;
                if (i < hp9Var.d) {
                    jSONArray.put(((j04) hp9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            v0e.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
