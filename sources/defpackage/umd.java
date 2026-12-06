package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class umd extends sqd {
    public final byte r;
    public final vg9 s;
    public final Object t;

    public umd(vg9 vg9Var, int[] iArr) {
        super(vg9Var, true);
        this.r = (byte) 0;
        this.s = vg9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        vg9 vg9Var = this.s;
        switch (b) {
            case 0:
                emd emdVar = vg9Var.c;
                lmd o = o();
                int[] iArr = (int[]) obj;
                emdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = emdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", emdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                emdVar.n(l, jSONObject.toString());
                emdVar.s.a(l, o);
                return;
            case 1:
                emd emdVar2 = vg9Var.c;
                lmd o2 = o();
                yx6 yx6Var = (yx6) obj;
                emdVar2.getClass();
                MediaInfo mediaInfo = yx6Var.a;
                ry6 ry6Var = yx6Var.b;
                if (mediaInfo == null && ry6Var == null) {
                    eg6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = yx6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = yx6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (ry6Var != null) {
                        jSONObject2.put("queueData", ry6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", yx6Var.c);
                    long j = yx6Var.d;
                    if (j != -1) {
                        Pattern pattern = we1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", yx6Var.e);
                    jSONObject2.putOpt("credentials", yx6Var.r);
                    jSONObject2.putOpt("credentialsType", yx6Var.s);
                    jSONObject2.putOpt("atvCredentials", yx6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", yx6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", yx6Var.n);
                    jSONObject2.put("requestId", yx6Var.y);
                } catch (JSONException e) {
                    zi6 zi6Var = yx6.E;
                    Log.e(zi6Var.a, zi6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = emdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                emdVar2.n(l2, jSONObject2.toString());
                emdVar2.j.a(l2, o2);
                return;
            default:
                emd emdVar3 = vg9Var.c;
                lmd o3 = o();
                emdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = emdVar3.l();
                long j2 = ((g17) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", emdVar3.p());
                    Pattern pattern2 = we1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                emdVar3.n(l3, jSONObject3.toString());
                emdVar3.g = Long.valueOf(j2);
                emdVar3.m.a(l3, new bec(emdVar3, o3, (byte) 11));
                return;
        }
    }

    public umd(vg9 vg9Var, Object obj, byte b) {
        super(vg9Var, false);
        this.r = b;
        this.s = vg9Var;
        this.t = obj;
    }
}
