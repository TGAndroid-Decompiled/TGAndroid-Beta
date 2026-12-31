package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class gng extends drg {
    public final byte r;
    public final ie9 s;
    public final Object t;

    public gng(ie9 ie9Var, int[] iArr) {
        super(ie9Var, true);
        this.r = (byte) 0;
        this.s = ie9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        ie9 ie9Var = this.s;
        switch (b) {
            case 0:
                qmg qmgVar = ie9Var.c;
                xmg o = o();
                int[] iArr = (int[]) obj;
                qmgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = qmgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", qmgVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                qmgVar.n(l, jSONObject.toString());
                qmgVar.s.a(l, o);
                return;
            case 1:
                qmg qmgVar2 = ie9Var.c;
                xmg o2 = o();
                bx6 bx6Var = (bx6) obj;
                qmgVar2.getClass();
                MediaInfo mediaInfo = bx6Var.a;
                ux6 ux6Var = bx6Var.b;
                if (mediaInfo == null && ux6Var == null) {
                    qf6.j("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = bx6Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = bx6Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (ux6Var != null) {
                        jSONObject2.put("queueData", ux6Var.b());
                    }
                    jSONObject2.putOpt("autoplay", bx6Var.c);
                    long j = bx6Var.d;
                    if (j != -1) {
                        Pattern pattern = se1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", bx6Var.e);
                    jSONObject2.putOpt("credentials", bx6Var.r);
                    jSONObject2.putOpt("credentialsType", bx6Var.s);
                    jSONObject2.putOpt("atvCredentials", bx6Var.w);
                    jSONObject2.putOpt("atvCredentialsType", bx6Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", bx6Var.n);
                    jSONObject2.put("requestId", bx6Var.y);
                } catch (JSONException e) {
                    ii6 ii6Var = bx6.H;
                    Log.e(ii6Var.a, ii6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = qmgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                qmgVar2.n(l2, jSONObject2.toString());
                qmgVar2.j.a(l2, o2);
                return;
            default:
                qmg qmgVar3 = ie9Var.c;
                xmg o3 = o();
                qmgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = qmgVar3.l();
                long j2 = ((g07) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", qmgVar3.p());
                    Pattern pattern2 = se1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                qmgVar3.n(l3, jSONObject3.toString());
                qmgVar3.g = Long.valueOf(j2);
                qmgVar3.m.a(l3, new k49(qmgVar3, o3, false, (byte) 27));
                return;
        }
    }

    public gng(ie9 ie9Var, Object obj, byte b) {
        super(ie9Var, false);
        this.r = b;
        this.s = ie9Var;
        this.t = obj;
    }
}
