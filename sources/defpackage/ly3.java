package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ly3 {
    public static final rv5 e = rv5.p(2, 1, 2);
    public final gj9 a;
    public final rv5 b;
    public final boolean c;
    public final boolean d;

    public ly3(c57 c57Var) {
        gj9 g = ((dv5) c57Var.b).g();
        this.a = g;
        boolean z = true;
        wyh.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        rv5 rv5Var = (rv5) c57Var.c;
        if (rv5Var.contains(-2)) {
            if (ky3.d(((ky3) g.get(0)).a) && !rv5Var.contains(1) && !rv5Var.contains(2)) {
                z = false;
            }
            wyh.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = rv5Var;
        this.c = rv5Var.contains(1);
        this.d = rv5Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                return false;
            }
            if (ky3.d(((ky3) gj9Var.get(i)).a)) {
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
                gj9 gj9Var = this.a;
                if (i < gj9Var.d) {
                    jSONArray.put(((ky3) gj9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            tgg.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
