package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class ceg extends sfg {
    public final byte r;
    public final double s;
    public final ai9 t;

    public ceg(ai9 ai9Var, double d, byte b) {
        super(ai9Var, false);
        this.r = b;
        this.t = ai9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ai9 ai9Var = this.t;
        switch (b) {
            case 0:
                hbg hbgVar = ai9Var.c;
                obg o = o();
                hbgVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = hbgVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", hbgVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    hbgVar.n(l, jSONObject.toString());
                    hbgVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                hbg hbgVar2 = ai9Var.c;
                obg o2 = o();
                if (hbgVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = hbgVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        dvh.i(hbgVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", hbgVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    hbgVar2.n(l2, jSONObject3.toString());
                    hbgVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
