package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class r14 {
    public static final n16 e = n16.p(2, 1, 2);
    public final zq9 a;
    public final n16 b;
    public final boolean c;
    public final boolean d;

    public r14(bm2 bm2Var) {
        zq9 g = ((z06) bm2Var.b).g();
        this.a = g;
        boolean z = true;
        alf.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        n16 n16Var = (n16) bm2Var.c;
        if (n16Var.contains(-2)) {
            if (q14.d(((q14) g.get(0)).a) && !n16Var.contains(1) && !n16Var.contains(2)) {
                z = false;
            }
            alf.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = n16Var;
        this.c = n16Var.contains(1);
        this.d = n16Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                return false;
            }
            if (q14.d(((q14) zq9Var.get(i)).a)) {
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
                zq9 zq9Var = this.a;
                if (i < zq9Var.d) {
                    jSONArray.put(((q14) zq9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            j3e.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
