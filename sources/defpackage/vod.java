package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class vod extends oqd {
    public final byte r;
    public final double s;
    public final kg9 t;

    public vod(kg9 kg9Var, double d, byte b) {
        super(kg9Var, false);
        this.r = b;
        this.t = kg9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        kg9 kg9Var = this.t;
        switch (b) {
            case 0:
                zld zldVar = kg9Var.c;
                gmd o = o();
                zldVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = zldVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", zldVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    zldVar.n(l, jSONObject.toString());
                    zldVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                zld zldVar2 = kg9Var.c;
                gmd o2 = o();
                if (zldVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = zldVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        n4f.i(zldVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", zldVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    zldVar2.n(l2, jSONObject3.toString());
                    zldVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
