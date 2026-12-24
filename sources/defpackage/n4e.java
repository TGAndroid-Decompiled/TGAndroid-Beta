package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class n4e extends f6e {
    public final byte r;
    public final double s;
    public final lr9 t;

    public n4e(lr9 lr9Var, double d, byte b) {
        super(lr9Var, false);
        this.r = b;
        this.t = lr9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        lr9 lr9Var = this.t;
        switch (b) {
            case 0:
                s1e s1eVar = lr9Var.c;
                z1e o = o();
                s1eVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = s1eVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", s1eVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    s1eVar.n(l, jSONObject.toString());
                    s1eVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                s1e s1eVar2 = lr9Var.c;
                z1e o2 = o();
                if (s1eVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = s1eVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        zkf.i(s1eVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", s1eVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    s1eVar2.n(l2, jSONObject3.toString());
                    s1eVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
