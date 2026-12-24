package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class avd extends twd {
    public final byte r;
    public final double s;
    public final sk9 t;

    public avd(sk9 sk9Var, double d, byte b) {
        super(sk9Var, false);
        this.r = b;
        this.t = sk9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        sk9 sk9Var = this.t;
        switch (b) {
            case 0:
                esd esdVar = sk9Var.c;
                lsd o = o();
                esdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = esdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", esdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    esdVar.n(l, jSONObject.toString());
                    esdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                esd esdVar2 = sk9Var.c;
                lsd o2 = o();
                if (esdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = esdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        raf.i(esdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", esdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    esdVar2.n(l2, jSONObject3.toString());
                    esdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
