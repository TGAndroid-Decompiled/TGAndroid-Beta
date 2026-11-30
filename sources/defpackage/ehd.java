package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ehd extends cld {
    public final byte r;
    public final dc9 s;
    public final Object t;

    public ehd(dc9 dc9Var, int[] iArr) {
        super(dc9Var, true);
        this.r = (byte) 0;
        this.s = dc9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        dc9 dc9Var = this.s;
        switch (b) {
            case 0:
                ogd ogdVar = dc9Var.c;
                vgd o = o();
                int[] iArr = (int[]) obj;
                ogdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ogdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", ogdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                ogdVar.n(l, jSONObject.toString());
                ogdVar.s.a(l, o);
                return;
            case 1:
                ogd ogdVar2 = dc9Var.c;
                vgd o2 = o();
                ou6 ou6Var = (ou6) obj;
                ogdVar2.getClass();
                MediaInfo mediaInfo = ou6Var.a;
                hv6 hv6Var = ou6Var.b;
                if (mediaInfo == null && hv6Var == null) {
                    kr5.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = ou6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = ou6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (hv6Var != null) {
                        jSONObject2.put("queueData", hv6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", ou6Var.c);
                    long j = ou6Var.d;
                    if (j != -1) {
                        Pattern pattern = sd1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", ou6Var.e);
                    jSONObject2.putOpt("credentials", ou6Var.r);
                    jSONObject2.putOpt("credentialsType", ou6Var.s);
                    jSONObject2.putOpt("atvCredentials", ou6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", ou6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", ou6Var.n);
                    jSONObject2.put("requestId", ou6Var.y);
                } catch (JSONException e) {
                    mf6 mf6Var = ou6.E;
                    Log.e(mf6Var.a, mf6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = ogdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                ogdVar2.n(l2, jSONObject2.toString());
                ogdVar2.j.a(l2, o2);
                return;
            default:
                ogd ogdVar3 = dc9Var.c;
                vgd o3 = o();
                ogdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ogdVar3.l();
                long j2 = ((wx6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", ogdVar3.p());
                    Pattern pattern2 = sd1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                ogdVar3.n(l3, jSONObject3.toString());
                ogdVar3.g = Long.valueOf(j2);
                ogdVar3.m.a(l3, new qkc(ogdVar3, o3, (byte) 8));
                return;
        }
    }

    public ehd(dc9 dc9Var, Object obj, byte b) {
        super(dc9Var, false);
        this.r = b;
        this.s = dc9Var;
        this.t = obj;
    }
}
