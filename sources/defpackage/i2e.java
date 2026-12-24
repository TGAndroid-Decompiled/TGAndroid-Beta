package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class i2e extends f6e {
    public final byte r;
    public final lr9 s;
    public final Object t;

    public i2e(lr9 lr9Var, int[] iArr) {
        super(lr9Var, true);
        this.r = (byte) 0;
        this.s = lr9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        lr9 lr9Var = this.s;
        switch (b) {
            case 0:
                s1e s1eVar = lr9Var.c;
                z1e o = o();
                int[] iArr = (int[]) obj;
                s1eVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = s1eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", s1eVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                s1eVar.n(l, jSONObject.toString());
                s1eVar.s.a(l, o);
                return;
            case 1:
                s1e s1eVar2 = lr9Var.c;
                z1e o2 = o();
                x67 x67Var = (x67) obj;
                s1eVar2.getClass();
                MediaInfo mediaInfo = x67Var.a;
                o77 o77Var = x67Var.b;
                if (mediaInfo == null && o77Var == null) {
                    wo6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = x67Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = x67Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (o77Var != null) {
                        jSONObject2.put("queueData", o77Var.b());
                    }
                    jSONObject2.putOpt("autoplay", x67Var.c);
                    long j = x67Var.d;
                    if (j != -1) {
                        Pattern pattern = vg1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", x67Var.e);
                    jSONObject2.putOpt("credentials", x67Var.r);
                    jSONObject2.putOpt("credentialsType", x67Var.s);
                    jSONObject2.putOpt("atvCredentials", x67Var.w);
                    jSONObject2.putOpt("atvCredentialsType", x67Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", x67Var.n);
                    jSONObject2.put("requestId", x67Var.y);
                } catch (JSONException e) {
                    sr6 sr6Var = x67.H;
                    Log.e(sr6Var.a, sr6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = s1eVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                s1eVar2.n(l2, jSONObject2.toString());
                s1eVar2.j.a(l2, o2);
                return;
            default:
                s1e s1eVar3 = lr9Var.c;
                z1e o3 = o();
                s1eVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = s1eVar3.l();
                long j2 = ((ca7) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", s1eVar3.p());
                    Pattern pattern2 = vg1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                s1eVar3.n(l3, jSONObject3.toString());
                s1eVar3.g = Long.valueOf(j2);
                s1eVar3.m.a(l3, new s8b(s1eVar3, o3, false, (byte) 15));
                return;
        }
    }

    public i2e(lr9 lr9Var, Object obj, byte b) {
        super(lr9Var, false);
        this.r = b;
        this.s = lr9Var;
        this.t = obj;
    }
}
