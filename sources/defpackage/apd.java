package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class apd extends sqd {
    public final byte r;
    public final double s;
    public final vg9 t;

    public apd(vg9 vg9Var, double d, byte b) {
        super(vg9Var, false);
        this.r = b;
        this.t = vg9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        vg9 vg9Var = this.t;
        switch (b) {
            case 0:
                emd emdVar = vg9Var.c;
                lmd o = o();
                emdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = emdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", emdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    emdVar.n(l, jSONObject.toString());
                    emdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                emd emdVar2 = vg9Var.c;
                lmd o2 = o();
                if (emdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = emdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        r4f.i(emdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", emdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    emdVar2.n(l2, jSONObject3.toString());
                    emdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
