package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class mpd extends ktd {
    public final byte r;
    public final xi9 s;
    public final Object t;

    public mpd(xi9 xi9Var, int[] iArr) {
        super(xi9Var, true);
        this.r = (byte) 0;
        this.s = xi9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        xi9 xi9Var = this.s;
        switch (b) {
            case 0:
                wod wodVar = xi9Var.c;
                dpd o = o();
                int[] iArr = (int[]) obj;
                wodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = wodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", wodVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                wodVar.n(l, jSONObject.toString());
                wodVar.s.a(l, o);
                return;
            case 1:
                wod wodVar2 = xi9Var.c;
                dpd o2 = o();
                sz6 sz6Var = (sz6) obj;
                wodVar2.getClass();
                MediaInfo mediaInfo = sz6Var.a;
                l07 l07Var = sz6Var.b;
                if (mediaInfo == null && l07Var == null) {
                    ji6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = sz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = sz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (l07Var != null) {
                        jSONObject2.put("queueData", l07Var.b());
                    }
                    jSONObject2.putOpt("autoplay", sz6Var.c);
                    long j = sz6Var.d;
                    if (j != -1) {
                        Pattern pattern = ef1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", sz6Var.e);
                    jSONObject2.putOpt("credentials", sz6Var.r);
                    jSONObject2.putOpt("credentialsType", sz6Var.s);
                    jSONObject2.putOpt("atvCredentials", sz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", sz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", sz6Var.n);
                    jSONObject2.put("requestId", sz6Var.y);
                } catch (JSONException e) {
                    el6 el6Var = sz6.E;
                    Log.e(el6Var.a, el6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = wodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                wodVar2.n(l2, jSONObject2.toString());
                wodVar2.j.a(l2, o2);
                return;
            default:
                wod wodVar3 = xi9Var.c;
                dpd o3 = o();
                wodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = wodVar3.l();
                long j2 = ((y27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", wodVar3.p());
                    Pattern pattern2 = ef1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                wodVar3.n(l3, jSONObject3.toString());
                wodVar3.g = Long.valueOf(j2);
                wodVar3.m.a(l3, new ugc(wodVar3, o3, (byte) 11));
                return;
        }
    }

    public mpd(xi9 xi9Var, Object obj, byte b) {
        super(xi9Var, false);
        this.r = b;
        this.s = xi9Var;
        this.t = obj;
    }
}
