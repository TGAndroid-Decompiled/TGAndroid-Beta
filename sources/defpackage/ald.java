package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ald extends zod {
    public final byte r;
    public final ff9 s;
    public final Object t;

    public ald(ff9 ff9Var, int[] iArr) {
        super(ff9Var, true);
        this.r = (byte) 0;
        this.s = ff9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ff9 ff9Var = this.s;
        switch (b) {
            case 0:
                kkd kkdVar = ff9Var.c;
                rkd o = o();
                int[] iArr = (int[]) obj;
                kkdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = kkdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", kkdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                kkdVar.n(l, jSONObject.toString());
                kkdVar.s.a(l, o);
                return;
            case 1:
                kkd kkdVar2 = ff9Var.c;
                rkd o2 = o();
                hx6 hx6Var = (hx6) obj;
                kkdVar2.getClass();
                MediaInfo mediaInfo = hx6Var.a;
                ay6 ay6Var = hx6Var.b;
                if (mediaInfo == null && ay6Var == null) {
                    of6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = hx6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = hx6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (ay6Var != null) {
                        jSONObject2.put("queueData", ay6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", hx6Var.c);
                    long j = hx6Var.d;
                    if (j != -1) {
                        Pattern pattern = qe1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", hx6Var.e);
                    jSONObject2.putOpt("credentials", hx6Var.r);
                    jSONObject2.putOpt("credentialsType", hx6Var.s);
                    jSONObject2.putOpt("atvCredentials", hx6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", hx6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", hx6Var.n);
                    jSONObject2.put("requestId", hx6Var.y);
                } catch (JSONException e) {
                    ji6 ji6Var = hx6.E;
                    Log.e(ji6Var.a, ji6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = kkdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                kkdVar2.n(l2, jSONObject2.toString());
                kkdVar2.j.a(l2, o2);
                return;
            default:
                kkd kkdVar3 = ff9Var.c;
                rkd o3 = o();
                kkdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = kkdVar3.l();
                long j2 = ((p07) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", kkdVar3.p());
                    Pattern pattern2 = qe1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                kkdVar3.n(l3, jSONObject3.toString());
                kkdVar3.g = Long.valueOf(j2);
                kkdVar3.m.a(l3, new qib(kkdVar3, o3, (byte) 13));
                return;
        }
    }

    public ald(ff9 ff9Var, Object obj, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.s = ff9Var;
        this.t = obj;
    }
}
