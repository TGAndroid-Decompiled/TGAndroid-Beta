package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class plf extends mpf {
    public final byte r;
    public final fr9 s;
    public final Object t;

    public plf(fr9 fr9Var, int[] iArr) {
        super(fr9Var, true);
        this.r = (byte) 0;
        this.s = fr9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        fr9 fr9Var = this.s;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                int[] iArr = (int[]) obj;
                zkfVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = zkfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", zkfVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                zkfVar.n(l, jSONObject.toString());
                zkfVar.s.a(l, o);
                return;
            case 1:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                q67 q67Var = (q67) obj;
                zkfVar2.getClass();
                MediaInfo mediaInfo = q67Var.a;
                h77 h77Var = q67Var.b;
                if (mediaInfo == null && h77Var == null) {
                    po6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = q67Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = q67Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (h77Var != null) {
                        jSONObject2.put("queueData", h77Var.b());
                    }
                    jSONObject2.putOpt("autoplay", q67Var.c);
                    long j = q67Var.d;
                    if (j != -1) {
                        Pattern pattern = pg1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", q67Var.e);
                    jSONObject2.putOpt("credentials", q67Var.r);
                    jSONObject2.putOpt("credentialsType", q67Var.s);
                    jSONObject2.putOpt("atvCredentials", q67Var.w);
                    jSONObject2.putOpt("atvCredentialsType", q67Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", q67Var.n);
                    jSONObject2.put("requestId", q67Var.y);
                } catch (JSONException e) {
                    lr6 lr6Var = q67.H;
                    Log.e(lr6Var.a, lr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = zkfVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                zkfVar2.n(l2, jSONObject2.toString());
                zkfVar2.j.a(l2, o2);
                return;
            default:
                zkf zkfVar3 = fr9Var.c;
                glf o3 = o();
                zkfVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = zkfVar3.l();
                long j2 = ((u97) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", zkfVar3.p());
                    Pattern pattern2 = pg1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                zkfVar3.n(l3, jSONObject3.toString());
                zkfVar3.g = Long.valueOf(j2);
                zkfVar3.m.a(l3, new l8b(zkfVar3, o3, false, (byte) 15));
                return;
        }
    }

    public plf(fr9 fr9Var, Object obj, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.s = fr9Var;
        this.t = obj;
    }
}
