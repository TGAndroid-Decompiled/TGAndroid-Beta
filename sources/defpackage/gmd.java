package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class gmd extends znd {
    public final byte r;
    public final double s;
    public final pe9 t;

    public gmd(pe9 pe9Var, double d, byte b) {
        super(pe9Var, false);
        this.r = b;
        this.t = pe9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        pe9 pe9Var = this.t;
        switch (b) {
            case 0:
                kjd kjdVar = pe9Var.c;
                rjd o = o();
                kjdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = kjdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", kjdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    kjdVar.n(l, jSONObject.toString());
                    kjdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                kjd kjdVar2 = pe9Var.c;
                rjd o2 = o();
                if (kjdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = kjdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        x1f.i(kjdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", kjdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    kjdVar2.n(l2, jSONObject3.toString());
                    kjdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
