package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class nnd extends lrd {
    public final byte r;
    public final yh9 s;
    public final Object t;

    public nnd(yh9 yh9Var, int[] iArr) {
        super(yh9Var, true);
        this.r = (byte) 0;
        this.s = yh9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        yh9 yh9Var = this.s;
        switch (b) {
            case 0:
                xmd xmdVar = yh9Var.c;
                end o = o();
                int[] iArr = (int[]) obj;
                xmdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = xmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", xmdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                xmdVar.n(l, jSONObject.toString());
                xmdVar.s.a(l, o);
                return;
            case 1:
                xmd xmdVar2 = yh9Var.c;
                end o2 = o();
                dz6 dz6Var = (dz6) obj;
                xmdVar2.getClass();
                MediaInfo mediaInfo = dz6Var.a;
                wz6 wz6Var = dz6Var.b;
                if (mediaInfo == null && wz6Var == null) {
                    jh6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = dz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = dz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (wz6Var != null) {
                        jSONObject2.put("queueData", wz6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", dz6Var.c);
                    long j = dz6Var.d;
                    if (j != -1) {
                        Pattern pattern = bf1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", dz6Var.e);
                    jSONObject2.putOpt("credentials", dz6Var.r);
                    jSONObject2.putOpt("credentialsType", dz6Var.s);
                    jSONObject2.putOpt("atvCredentials", dz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", dz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", dz6Var.n);
                    jSONObject2.put("requestId", dz6Var.y);
                } catch (JSONException e) {
                    ek6 ek6Var = dz6.E;
                    Log.e(ek6Var.a, ek6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = xmdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                xmdVar2.n(l2, jSONObject2.toString());
                xmdVar2.j.a(l2, o2);
                return;
            default:
                xmd xmdVar3 = yh9Var.c;
                end o3 = o();
                xmdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = xmdVar3.l();
                long j2 = ((k27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", xmdVar3.p());
                    Pattern pattern2 = bf1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                xmdVar3.n(l3, jSONObject3.toString());
                xmdVar3.g = Long.valueOf(j2);
                xmdVar3.m.a(l3, new vec(xmdVar3, o3, (byte) 11));
                return;
        }
    }

    public nnd(yh9 yh9Var, Object obj, byte b) {
        super(yh9Var, false);
        this.r = b;
        this.s = yh9Var;
        this.t = obj;
    }
}
