package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class fnd extends yod {
    public final byte r;
    public final double s;
    public final ff9 t;

    public fnd(ff9 ff9Var, double d, byte b) {
        super(ff9Var, false);
        this.r = b;
        this.t = ff9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ff9 ff9Var = this.t;
        switch (b) {
            case 0:
                jkd jkdVar = ff9Var.c;
                qkd o = o();
                jkdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = jkdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", jkdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    jkdVar.n(l, jSONObject.toString());
                    jkdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                jkd jkdVar2 = ff9Var.c;
                qkd o2 = o();
                if (jkdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = jkdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        u2f.i(jkdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", jkdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    jkdVar2.n(l2, jSONObject3.toString());
                    jkdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
