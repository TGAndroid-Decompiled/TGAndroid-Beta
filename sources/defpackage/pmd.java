package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class pmd extends oqd {
    public final byte r;
    public final kg9 s;
    public final Object t;

    public pmd(kg9 kg9Var, int[] iArr) {
        super(kg9Var, true);
        this.r = (byte) 0;
        this.s = kg9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        kg9 kg9Var = this.s;
        switch (b) {
            case 0:
                zld zldVar = kg9Var.c;
                gmd o = o();
                int[] iArr = (int[]) obj;
                zldVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = zldVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", zldVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                zldVar.n(l, jSONObject.toString());
                zldVar.s.a(l, o);
                return;
            case 1:
                zld zldVar2 = kg9Var.c;
                gmd o2 = o();
                sx6 sx6Var = (sx6) obj;
                zldVar2.getClass();
                MediaInfo mediaInfo = sx6Var.a;
                my6 my6Var = sx6Var.b;
                if (mediaInfo == null && my6Var == null) {
                    zf6.i("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = sx6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = sx6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (my6Var != null) {
                        jSONObject2.put("queueData", my6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", sx6Var.c);
                    long j = sx6Var.d;
                    if (j != -1) {
                        Pattern pattern = re1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", sx6Var.e);
                    jSONObject2.putOpt("credentials", sx6Var.r);
                    jSONObject2.putOpt("credentialsType", sx6Var.s);
                    jSONObject2.putOpt("atvCredentials", sx6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", sx6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", sx6Var.n);
                    jSONObject2.put("requestId", sx6Var.y);
                } catch (JSONException e) {
                    ui6 ui6Var = sx6.E;
                    Log.e(ui6Var.a, ui6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = zldVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                zldVar2.n(l2, jSONObject2.toString());
                zldVar2.j.a(l2, o2);
                return;
            default:
                zld zldVar3 = kg9Var.c;
                gmd o3 = o();
                zldVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = zldVar3.l();
                long j2 = ((a17) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", zldVar3.p());
                    Pattern pattern2 = re1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                zldVar3.n(l3, jSONObject3.toString());
                zldVar3.g = Long.valueOf(j2);
                zldVar3.m.a(l3, new dkb(zldVar3, o3, (byte) 13));
                return;
        }
    }

    public pmd(kg9 kg9Var, Object obj, byte b) {
        super(kg9Var, false);
        this.r = b;
        this.s = kg9Var;
        this.t = obj;
    }
}
