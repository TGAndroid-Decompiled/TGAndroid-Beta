package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class uzd extends q3e {
    public final byte r;
    public final tp9 s;
    public final Object t;

    public uzd(tp9 tp9Var, int[] iArr) {
        super(tp9Var, true);
        this.r = (byte) 0;
        this.s = tp9Var;
        this.t = iArr;
    }

    @Override
    public final void n() {
        byte b = this.r;
        Object obj = this.t;
        tp9 tp9Var = this.s;
        switch (b) {
            case 0:
                ezd ezdVar = tp9Var.c;
                lzd o = o();
                int[] iArr = (int[]) obj;
                ezdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ezdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "QUEUE_GET_ITEMS");
                    jSONObject.put("mediaSessionId", ezdVar.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                ezdVar.n(l, jSONObject.toString());
                ezdVar.s.a(l, o);
                return;
            case 1:
                ezd ezdVar2 = tp9Var.c;
                lzd o2 = o();
                l57 l57Var = (l57) obj;
                ezdVar2.getClass();
                MediaInfo mediaInfo = l57Var.a;
                c67 c67Var = l57Var.b;
                if (mediaInfo == null && c67Var == null) {
                    nn6.k("MediaInfo and MediaQueueData should not be both null");
                    return;
                }
                long[] jArr = l57Var.f;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = l57Var.a;
                    if (mediaInfo2 != null) {
                        jSONObject2.put("media", mediaInfo2.b());
                    }
                    if (c67Var != null) {
                        jSONObject2.put("queueData", c67Var.b());
                    }
                    jSONObject2.putOpt("autoplay", l57Var.c);
                    long j = l57Var.d;
                    if (j != -1) {
                        Pattern pattern = vf1.a;
                        jSONObject2.put("currentTime", j / 1000.0d);
                    }
                    jSONObject2.put("playbackRate", l57Var.e);
                    jSONObject2.putOpt("credentials", l57Var.r);
                    jSONObject2.putOpt("credentialsType", l57Var.s);
                    jSONObject2.putOpt("atvCredentials", l57Var.w);
                    jSONObject2.putOpt("atvCredentialsType", l57Var.x);
                    if (jArr != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jArr.length; i2++) {
                            jSONArray2.put(i2, jArr[i2]);
                        }
                        jSONObject2.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject2.putOpt("customData", l57Var.n);
                    jSONObject2.put("requestId", l57Var.y);
                } catch (JSONException e) {
                    jq6 jq6Var = l57.H;
                    Log.e(jq6Var.a, jq6Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                    jSONObject2 = new JSONObject();
                }
                long l2 = ezdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                ezdVar2.n(l2, jSONObject2.toString());
                ezdVar2.j.a(l2, o2);
                return;
            default:
                ezd ezdVar3 = tp9Var.c;
                lzd o3 = o();
                ezdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ezdVar3.l();
                long j2 = ((q87) obj).a;
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "SEEK");
                    jSONObject3.put("mediaSessionId", ezdVar3.p());
                    Pattern pattern2 = vf1.a;
                    jSONObject3.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                ezdVar3.n(l3, jSONObject3.toString());
                ezdVar3.g = Long.valueOf(j2);
                ezdVar3.m.a(l3, new iga(ezdVar3, o3, false, (byte) 18));
                return;
        }
    }

    public uzd(tp9 tp9Var, Object obj, byte b) {
        super(tp9Var, false);
        this.r = b;
        this.s = tp9Var;
        this.t = obj;
    }
}
