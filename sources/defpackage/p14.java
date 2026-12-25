package defpackage;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class p14 {
    public static final j16 e = j16.p(2, 1, 2);
    public final zp9 a;
    public final j16 b;
    public final boolean c;
    public final boolean d;

    public p14(zl2 zl2Var) {
        zp9 g = ((v06) zl2Var.b).g();
        this.a = g;
        boolean z = true;
        tjf.e("The sequence must contain at least one EditedMediaItem.", !g.isEmpty());
        j16 j16Var = (j16) zl2Var.c;
        if (j16Var.contains(-2)) {
            if (o14.d(((o14) g.get(0)).a) && !j16Var.contains(1) && !j16Var.contains(2)) {
                z = false;
            }
            tjf.e("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = j16Var;
        this.c = j16Var.contains(1);
        this.d = j16Var.contains(2);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            zp9 zp9Var = this.a;
            if (i >= zp9Var.d) {
                return false;
            }
            if (o14.d(((o14) zp9Var.get(i)).a)) {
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
                zp9 zp9Var = this.a;
                if (i < zp9Var.d) {
                    jSONArray.put(((o14) zp9Var.get(i)).f());
                    i++;
                } else {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
            }
        } catch (JSONException e2) {
            b2e.h("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
