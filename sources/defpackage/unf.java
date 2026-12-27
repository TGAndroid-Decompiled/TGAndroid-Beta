package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class unf extends mpf {
    public final byte r;
    public final double s;
    public final fr9 t;

    public unf(fr9 fr9Var, double d, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.t = fr9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        fr9 fr9Var = this.t;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                zkfVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = zkfVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", zkfVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    zkfVar.n(l, jSONObject.toString());
                    zkfVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                if (zkfVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = zkfVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        g4h.i(zkfVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", zkfVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    zkfVar2.n(l2, jSONObject3.toString());
                    zkfVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
