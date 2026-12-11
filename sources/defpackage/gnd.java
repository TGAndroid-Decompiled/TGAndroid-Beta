package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class gnd extends erd {
    public final byte r;
    public final ph9 s;
    public final Object t;

    public gnd(ph9 ph9Var, int[] iArr) {
        super(ph9Var, true);
        this.r = (byte) 0;
        this.s = ph9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ph9 ph9Var = this.s;
        switch (b) {
            case 0:
                qmd qmdVar = ph9Var.c;
                xmd o = o();
                int[] iArr = (int[]) obj;
                qmdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = qmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", qmdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                qmdVar.n(l, jSONObject.toString());
                qmdVar.s.a(l, o);
                return;
            case 1:
                qmd qmdVar2 = ph9Var.c;
                xmd o2 = o();
                ry6 ry6Var = (ry6) obj;
                qmdVar2.getClass();
                MediaInfo mediaInfo = ry6Var.a;
                kz6 kz6Var = ry6Var.b;
                if (mediaInfo == null && kz6Var == null) {
                    ih6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = ry6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = ry6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (kz6Var != null) {
                        jSONObject2.put("queueData", kz6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", ry6Var.c);
                    long j = ry6Var.d;
                    if (j != -1) {
                        Pattern pattern = af1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", ry6Var.e);
                    jSONObject2.putOpt("credentials", ry6Var.r);
                    jSONObject2.putOpt("credentialsType", ry6Var.s);
                    jSONObject2.putOpt("atvCredentials", ry6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", ry6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", ry6Var.n);
                    jSONObject2.put("requestId", ry6Var.y);
                } catch (JSONException e) {
                    dk6 dk6Var = ry6.E;
                    Log.e(dk6Var.a, dk6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = qmdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                qmdVar2.n(l2, jSONObject2.toString());
                qmdVar2.j.a(l2, o2);
                return;
            default:
                qmd qmdVar3 = ph9Var.c;
                xmd o3 = o();
                qmdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = qmdVar3.l();
                long j2 = ((y17) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", qmdVar3.p());
                    Pattern pattern2 = af1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                qmdVar3.n(l3, jSONObject3.toString());
                qmdVar3.g = Long.valueOf(j2);
                qmdVar3.m.a(l3, new qec(qmdVar3, o3, (byte) 11));
                return;
        }
    }

    public gnd(ph9 ph9Var, Object obj, byte b) {
        super(ph9Var, false);
        this.r = b;
        this.s = ph9Var;
        this.t = obj;
    }
}
