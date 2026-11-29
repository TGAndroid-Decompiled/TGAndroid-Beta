package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class qhd extends old {
    public final byte r;
    public final nc9 s;
    public final Object t;

    public qhd(nc9 nc9Var, int[] iArr) {
        super(nc9Var, true);
        this.r = (byte) 0;
        this.s = nc9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        nc9 nc9Var = this.s;
        switch (b) {
            case 0:
                ahd ahdVar = nc9Var.c;
                hhd o = o();
                int[] iArr = (int[]) obj;
                ahdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ahdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", ahdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                ahdVar.n(l, jSONObject.toString());
                ahdVar.s.a(l, o);
                return;
            case 1:
                ahd ahdVar2 = nc9Var.c;
                hhd o2 = o();
                iv6 iv6Var = (iv6) obj;
                ahdVar2.getClass();
                MediaInfo mediaInfo = iv6Var.a;
                bw6 bw6Var = iv6Var.b;
                if (mediaInfo == null && bw6Var == null) {
                    no5.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = iv6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = iv6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (bw6Var != null) {
                        jSONObject2.put("queueData", bw6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", iv6Var.c);
                    long j = iv6Var.d;
                    if (j != -1) {
                        Pattern pattern = re1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", iv6Var.e);
                    jSONObject2.putOpt("credentials", iv6Var.r);
                    jSONObject2.putOpt("credentialsType", iv6Var.s);
                    jSONObject2.putOpt("atvCredentials", iv6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", iv6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", iv6Var.n);
                    jSONObject2.put("requestId", iv6Var.y);
                } catch (JSONException e) {
                    hg6 hg6Var = iv6.E;
                    Log.e(hg6Var.a, hg6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = ahdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                ahdVar2.n(l2, jSONObject2.toString());
                ahdVar2.j.a(l2, o2);
                return;
            default:
                ahd ahdVar3 = nc9Var.c;
                hhd o3 = o();
                ahdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ahdVar3.l();
                long j2 = ((py6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", ahdVar3.p());
                    Pattern pattern2 = re1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                ahdVar3.n(l3, jSONObject3.toString());
                ahdVar3.g = Long.valueOf(j2);
                ahdVar3.m.a(l3, new nmb(ahdVar3, o3, (byte) 10));
                return;
        }
    }

    public qhd(nc9 nc9Var, Object obj, byte b) {
        super(nc9Var, false);
        this.r = b;
        this.s = nc9Var;
        this.t = obj;
    }
}
