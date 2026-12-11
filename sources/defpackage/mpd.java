package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class mpd extends erd {
    public final byte r;
    public final double s;
    public final ph9 t;

    public mpd(ph9 ph9Var, double d, byte b) {
        super(ph9Var, false);
        this.r = b;
        this.t = ph9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ph9 ph9Var = this.t;
        switch (b) {
            case 0:
                qmd qmdVar = ph9Var.c;
                xmd o = o();
                qmdVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = qmdVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", qmdVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    qmdVar.n(l, jSONObject.toString());
                    qmdVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                qmd qmdVar2 = ph9Var.c;
                xmd o2 = o();
                if (qmdVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = qmdVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        f5f.i(qmdVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", qmdVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    qmdVar2.n(l2, jSONObject3.toString());
                    qmdVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
