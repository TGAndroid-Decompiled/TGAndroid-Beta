package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class uw3 {
    public static final hs5 e = hs5.p(2, 1, 2);
    public final wd9 a;
    public final hs5 b;
    public final boolean c;
    public final boolean d;

    public uw3(oj3 oj3Var) {
        wd9 g = ((tr5) oj3Var.b).g();
        this.a = g;
        boolean z = true;
        a7i.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        hs5 hs5Var = (hs5) oj3Var.c;
        if (hs5Var.contains(-2)) {
            if (tw3.d(((tw3) g.get(0)).a) && !hs5Var.contains(1) && !hs5Var.contains(2)) {
                z = false;
            }
            a7i.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = hs5Var;
        this.c = hs5Var.contains(1);
        this.d = hs5Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            wd9 wd9Var = this.a;
            if (i >= wd9Var.d) {
                return false;
            }
            if (tw3.d(((tw3) wd9Var.get(i)).a)) {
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
                wd9 wd9Var = this.a;
                if (i < wd9Var.d) {
                    jSONArray.put(((tw3) wd9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            log.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
