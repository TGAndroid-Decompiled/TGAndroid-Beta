package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class cpd extends twd {
    public final byte r;
    public final sk9 s;

    public cpd(sk9 sk9Var) {
        super(sk9Var, true);
        this.r = (byte) 4;
        this.s = sk9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        sk9 sk9Var = this.s;
        switch (b) {
            case 0:
                esd esdVar = sk9Var.c;
                lsd o = o();
                esdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = esdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    t77 t77Var = esdVar.f;
                    if (t77Var != null) {
                        jSONObject.put("mediaSessionId", t77Var.b);
                    }
                } catch (JSONException unused) {
                }
                esdVar.n(l, jSONObject.toString());
                esdVar.p.a(l, o);
                return;
            case 1:
                sk9Var.c.a(o(), -1, null);
                return;
            case 2:
                sk9Var.c.a(o(), 1, null);
                return;
            case 3:
                sk9Var.c.a(o(), 0, 2);
                return;
            case 4:
                esd esdVar2 = sk9Var.c;
                lsd o2 = o();
                esdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = esdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", esdVar2.p());
                } catch (JSONException unused2) {
                }
                esdVar2.n(l2, jSONObject2.toString());
                esdVar2.r.a(l2, o2);
                return;
            case 5:
                esd esdVar3 = sk9Var.c;
                lsd o3 = o();
                esdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = esdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", esdVar3.p());
                } catch (JSONException unused3) {
                }
                esdVar3.n(l3, jSONObject3.toString());
                esdVar3.k.a(l3, o3);
                return;
            default:
                esd esdVar4 = sk9Var.c;
                lsd o4 = o();
                esdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = esdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", esdVar4.p());
                } catch (JSONException unused4) {
                }
                esdVar4.n(l4, jSONObject4.toString());
                esdVar4.l.a(l4, o4);
                return;
        }
    }

    public cpd(sk9 sk9Var, byte b) {
        super(sk9Var, false);
        this.r = b;
        this.s = sk9Var;
    }
}
