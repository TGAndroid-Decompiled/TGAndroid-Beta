package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class erd extends wsd {
    public final byte r;
    public final double s;
    public final ri9 t;

    public erd(ri9 ri9Var, double d, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.t = ri9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ri9 ri9Var = this.t;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                iodVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = iodVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", iodVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    iodVar.n(l, jSONObject.toString());
                    iodVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                if (iodVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = iodVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        z6f.i(iodVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", iodVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    iodVar2.n(l2, jSONObject3.toString());
                    iodVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
