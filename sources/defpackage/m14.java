package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class m14 {
    public static final f16 e = f16.p(2, 1, 2);
    public final tq9 a;
    public final f16 b;
    public final boolean c;
    public final boolean d;

    public m14(sl2 sl2Var) {
        tq9 g = ((r06) sl2Var.b).g();
        this.a = g;
        boolean z = true;
        i4h.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        f16 f16Var = (f16) sl2Var.c;
        if (f16Var.contains(-2)) {
            if (l14.d(((l14) g.get(0)).a) && !f16Var.contains(1) && !f16Var.contains(2)) {
                z = false;
            }
            i4h.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = f16Var;
        this.c = f16Var.contains(1);
        this.d = f16Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            tq9 tq9Var = this.a;
            if (i >= tq9Var.d) {
                return false;
            }
            if (l14.d(((l14) tq9Var.get(i)).a)) {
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
                tq9 tq9Var = this.a;
                if (i < tq9Var.d) {
                    jSONArray.put(((l14) tq9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            rmf.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
