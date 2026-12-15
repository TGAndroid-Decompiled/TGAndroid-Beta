package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class kpd extends itd {
    public final byte r;
    public final vi9 s;
    public final Object t;

    public kpd(vi9 vi9Var, int[] iArr) {
        super(vi9Var, true);
        this.r = (byte) 0;
        this.s = vi9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        vi9 vi9Var = this.s;
        switch (b) {
            case 0:
                uod uodVar = vi9Var.c;
                bpd o = o();
                int[] iArr = (int[]) obj;
                uodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = uodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", uodVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                uodVar.n(l, jSONObject.toString());
                uodVar.s.a(l, o);
                return;
            case 1:
                uod uodVar2 = vi9Var.c;
                bpd o2 = o();
                qz6 qz6Var = (qz6) obj;
                uodVar2.getClass();
                MediaInfo mediaInfo = qz6Var.a;
                j07 j07Var = qz6Var.b;
                if (mediaInfo == null && j07Var == null) {
                    hi6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = qz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = qz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (j07Var != null) {
                        jSONObject2.put("queueData", j07Var.b());
                    }
                    jSONObject2.putOpt("autoplay", qz6Var.c);
                    long j = qz6Var.d;
                    if (j != -1) {
                        Pattern pattern = ef1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", qz6Var.e);
                    jSONObject2.putOpt("credentials", qz6Var.r);
                    jSONObject2.putOpt("credentialsType", qz6Var.s);
                    jSONObject2.putOpt("atvCredentials", qz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", qz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", qz6Var.n);
                    jSONObject2.put("requestId", qz6Var.y);
                } catch (JSONException e) {
                    cl6 cl6Var = qz6.E;
                    Log.e(cl6Var.a, cl6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = uodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                uodVar2.n(l2, jSONObject2.toString());
                uodVar2.j.a(l2, o2);
                return;
            default:
                uod uodVar3 = vi9Var.c;
                bpd o3 = o();
                uodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = uodVar3.l();
                long j2 = ((w27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", uodVar3.p());
                    Pattern pattern2 = ef1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                uodVar3.n(l3, jSONObject3.toString());
                uodVar3.g = Long.valueOf(j2);
                uodVar3.m.a(l3, new sgc(uodVar3, o3, (byte) 11));
                return;
        }
    }

    public kpd(vi9 vi9Var, Object obj, byte b) {
        super(vi9Var, false);
        this.r = b;
        this.s = vi9Var;
        this.t = obj;
    }
}
