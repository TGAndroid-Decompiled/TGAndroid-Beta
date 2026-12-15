package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class ord extends gtd {
    public final byte r;
    public final double s;
    public final ui9 t;

    public ord(ui9 ui9Var, double d, byte b) {
        super(ui9Var, false);
        this.r = b;
        this.t = ui9Var;
        this.s = d;
    }

    @Override
    public final void n() {
        byte b = this.r;
        double d = this.s;
        ui9 ui9Var = this.t;
        switch (b) {
            case 0:
                sod sodVar = ui9Var.c;
                zod o = o();
                sodVar.getClass();
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    JSONObject jSONObject = new JSONObject();
                    long l = sodVar.l();
                    try {
                        jSONObject.put("requestId", l);
                        jSONObject.put("type", "SET_VOLUME");
                        jSONObject.put("mediaSessionId", sodVar.p());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("level", d);
                        jSONObject.put("volume", jSONObject2);
                    } catch (JSONException unused) {
                    }
                    sodVar.n(l, jSONObject.toString());
                    sodVar.n.a(l, o);
                    return;
                }
                throw new IllegalArgumentException("Volume cannot be " + d);
            default:
                sod sodVar2 = ui9Var.c;
                zod o2 = o();
                if (sodVar2.f != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    long l2 = sodVar2.l();
                    try {
                        jSONObject3.put("requestId", l2);
                        jSONObject3.put("type", "SET_PLAYBACK_RATE");
                        jSONObject3.put("playbackRate", d);
                        j7f.i(sodVar2.f, "mediaStatus should not be null");
                        jSONObject3.put("mediaSessionId", sodVar2.f.b);
                    } catch (JSONException unused2) {
                    }
                    sodVar2.n(l2, jSONObject3.toString());
                    sodVar2.u.a(l2, o2);
                    return;
                }
                throw new Exception();
        }
    }
}
