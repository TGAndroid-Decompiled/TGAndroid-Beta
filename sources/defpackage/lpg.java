package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class lpg extends drg {
    public final byte r;
    public final double s;
    public final ie9 t;

    public lpg(ie9 ie9Var, double d, byte b) {
        super(ie9Var, false);
        this.r = b;
        this.t = ie9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ie9 ie9Var = this.t;
        switch (b) {
            case 0:
                qmg qmgVar = ie9Var.c;
                xmg o = o();
                qmgVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = qmgVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", qmgVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    qmgVar.n(l, jSONObject.toString());
                    qmgVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                qmg qmgVar2 = ie9Var.c;
                xmg o2 = o();
                if (qmgVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = qmgVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        z6i.i(qmgVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", qmgVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    qmgVar2.n(l2, jSONObject3.toString());
                    qmgVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
