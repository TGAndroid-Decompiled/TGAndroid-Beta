package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class akd extends znd {
    public final byte r;
    public final pe9 s;
    public final Object t;

    public akd(pe9 pe9Var, int[] iArr) {
        super(pe9Var, true);
        this.r = (byte) 0;
        this.s = pe9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        pe9 pe9Var = this.s;
        switch (b) {
            case 0:
                kjd kjdVar = pe9Var.c;
                rjd o = o();
                int[] iArr = (int[]) obj;
                kjdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = kjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", kjdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                kjdVar.n(l, jSONObject.toString());
                kjdVar.s.a(l, o);
                return;
            case 1:
                kjd kjdVar2 = pe9Var.c;
                rjd o2 = o();
                nw6 nw6Var = (nw6) obj;
                kjdVar2.getClass();
                MediaInfo mediaInfo = nw6Var.a;
                hx6 hx6Var = nw6Var.b;
                if (mediaInfo == null && hx6Var == null) {
                    te6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = nw6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = nw6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (hx6Var != null) {
                        jSONObject2.put("queueData", hx6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", nw6Var.c);
                    long j = nw6Var.d;
                    if (j != -1) {
                        Pattern pattern = ee1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", nw6Var.e);
                    jSONObject2.putOpt("credentials", nw6Var.r);
                    jSONObject2.putOpt("credentialsType", nw6Var.s);
                    jSONObject2.putOpt("atvCredentials", nw6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", nw6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", nw6Var.n);
                    jSONObject2.put("requestId", nw6Var.y);
                } catch (JSONException e) {
                    oh6 oh6Var = nw6.E;
                    Log.e(oh6Var.a, oh6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = kjdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                kjdVar2.n(l2, jSONObject2.toString());
                kjdVar2.j.a(l2, o2);
                return;
            default:
                kjd kjdVar3 = pe9Var.c;
                rjd o3 = o();
                kjdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = kjdVar3.l();
                long j2 = ((vz6) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", kjdVar3.p());
                    Pattern pattern2 = ee1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                kjdVar3.n(l3, jSONObject3.toString());
                kjdVar3.g = Long.valueOf(j2);
                kjdVar3.m.a(l3, new qob(kjdVar3, o3, (byte) 10));
                return;
        }
    }

    public akd(pe9 pe9Var, Object obj, byte b) {
        super(pe9Var, false);
        this.r = b;
        this.s = pe9Var;
        this.t = obj;
    }
}
