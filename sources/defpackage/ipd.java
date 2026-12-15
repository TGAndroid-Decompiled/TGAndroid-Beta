package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ipd extends gtd {
    public final byte r;
    public final ui9 s;
    public final Object t;

    public ipd(ui9 ui9Var, int[] iArr) {
        super(ui9Var, true);
        this.r = (byte) 0;
        this.s = ui9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ui9 ui9Var = this.s;
        switch (b) {
            case 0:
                sod sodVar = ui9Var.c;
                zod o = o();
                int[] iArr = (int[]) obj;
                sodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = sodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", sodVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                sodVar.n(l, jSONObject.toString());
                sodVar.s.a(l, o);
                return;
            case 1:
                sod sodVar2 = ui9Var.c;
                zod o2 = o();
                pz6 pz6Var = (pz6) obj;
                sodVar2.getClass();
                MediaInfo mediaInfo = pz6Var.a;
                i07 i07Var = pz6Var.b;
                if (mediaInfo == null && i07Var == null) {
                    gi6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = pz6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = pz6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (i07Var != null) {
                        jSONObject2.put("queueData", i07Var.b());
                    }
                    jSONObject2.putOpt("autoplay", pz6Var.c);
                    long j = pz6Var.d;
                    if (j != -1) {
                        Pattern pattern = ef1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", pz6Var.e);
                    jSONObject2.putOpt("credentials", pz6Var.r);
                    jSONObject2.putOpt("credentialsType", pz6Var.s);
                    jSONObject2.putOpt("atvCredentials", pz6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", pz6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", pz6Var.n);
                    jSONObject2.put("requestId", pz6Var.y);
                } catch (JSONException e) {
                    bl6 bl6Var = pz6.E;
                    Log.e(bl6Var.a, bl6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = sodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                sodVar2.n(l2, jSONObject2.toString());
                sodVar2.j.a(l2, o2);
                return;
            default:
                sod sodVar3 = ui9Var.c;
                zod o3 = o();
                sodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = sodVar3.l();
                long j2 = ((v27) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", sodVar3.p());
                    Pattern pattern2 = ef1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                sodVar3.n(l3, jSONObject3.toString());
                sodVar3.g = Long.valueOf(j2);
                sodVar3.m.a(l3, new qgc(sodVar3, o3, (byte) 11));
                return;
        }
    }

    public ipd(ui9 ui9Var, Object obj, byte b) {
        super(ui9Var, false);
        this.r = b;
        this.s = ui9Var;
        this.t = obj;
    }
}
