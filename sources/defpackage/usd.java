package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class usd extends twd {
    public final byte r;
    public final sk9 s;
    public final Object t;

    public usd(sk9 sk9Var, int[] iArr) {
        super(sk9Var, true);
        this.r = (byte) 0;
        this.s = sk9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        sk9 sk9Var = this.s;
        switch (b) {
            case 0:
                esd esdVar = sk9Var.c;
                lsd o = o();
                int[] iArr = (int[]) obj;
                esdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = esdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", esdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                esdVar.n(l, jSONObject.toString());
                esdVar.s.a(l, o);
                return;
            case 1:
                esd esdVar2 = sk9Var.c;
                lsd o2 = o();
                u07 u07Var = (u07) obj;
                esdVar2.getClass();
                MediaInfo mediaInfo = u07Var.a;
                n17 n17Var = u07Var.b;
                if (mediaInfo == null && n17Var == null) {
                    vi6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = u07Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = u07Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (n17Var != null) {
                        jSONObject2.put("queueData", n17Var.b());
                    }
                    jSONObject2.putOpt("autoplay", u07Var.c);
                    long j = u07Var.d;
                    if (j != -1) {
                        Pattern pattern = af1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", u07Var.e);
                    jSONObject2.putOpt("credentials", u07Var.r);
                    jSONObject2.putOpt("credentialsType", u07Var.s);
                    jSONObject2.putOpt("atvCredentials", u07Var.w);
                    jSONObject2.putOpt("atvCredentialsType", u07Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", u07Var.n);
                    jSONObject2.put("requestId", u07Var.y);
                } catch (JSONException e) {
                    ql6 ql6Var = u07.E;
                    Log.e(ql6Var.a, ql6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = esdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                esdVar2.n(l2, jSONObject2.toString());
                esdVar2.j.a(l2, o2);
                return;
            default:
                esd esdVar3 = sk9Var.c;
                lsd o3 = o();
                esdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = esdVar3.l();
                long j2 = ((b47) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", esdVar3.p());
                    Pattern pattern2 = af1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                esdVar3.n(l3, jSONObject3.toString());
                esdVar3.g = Long.valueOf(j2);
                esdVar3.m.a(l3, new zob(esdVar3, o3, (byte) 13));
                return;
        }
    }

    public usd(sk9 sk9Var, Object obj, byte b) {
        super(sk9Var, false);
        this.r = b;
        this.s = sk9Var;
        this.t = obj;
    }
}
