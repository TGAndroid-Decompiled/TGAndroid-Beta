package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class kjd extends cld {
    public final byte r;
    public final double s;
    public final dc9 t;

    public kjd(dc9 dc9Var, double d, byte b) {
        super(dc9Var, false);
        this.r = b;
        this.t = dc9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        dc9 dc9Var = this.t;
        switch (b) {
            case 0:
                ogd ogdVar = dc9Var.c;
                vgd o = o();
                ogdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = ogdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", ogdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    ogdVar.n(l, jSONObject.toString());
                    ogdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                ogd ogdVar2 = dc9Var.c;
                vgd o2 = o();
                if (ogdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = ogdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        vye.i(ogdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", ogdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    ogdVar2.n(l2, jSONObject3.toString());
                    ogdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
