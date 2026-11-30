package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class cld extends umd {
    public final byte r;
    public final double s;
    public final kd9 t;

    public cld(kd9 kd9Var, double d, byte b) {
        super(kd9Var, false);
        this.r = b;
        this.t = kd9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        kd9 kd9Var = this.t;
        switch (b) {
            case 0:
                gid gidVar = kd9Var.c;
                nid o = o();
                gidVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = gidVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", gidVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    gidVar.n(l, jSONObject.toString());
                    gidVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                gid gidVar2 = kd9Var.c;
                nid o2 = o();
                if (gidVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = gidVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        r0f.i(gidVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", gidVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    gidVar2.n(l2, jSONObject3.toString());
                    gidVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
