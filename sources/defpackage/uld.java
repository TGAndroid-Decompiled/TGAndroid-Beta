package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class uld extends ktd {
    public final byte r;
    public final xi9 s;

    public uld(xi9 xi9Var) {
        super(xi9Var, true);
        this.r = (byte) 4;
        this.s = xi9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        xi9 xi9Var = this.s;
        switch (b) {
            case 0:
                wod wodVar = xi9Var.c;
                dpd o = o();
                wodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = wodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    q67 q67Var = wodVar.f;
                    if (q67Var != null) {
                        jSONObject.put("mediaSessionId", q67Var.b);
                    }
                } catch (JSONException unused) {
                }
                wodVar.n(l, jSONObject.toString());
                wodVar.p.a(l, o);
                return;
            case 1:
                xi9Var.c.a(o(), -1, null);
                return;
            case 2:
                xi9Var.c.a(o(), 1, null);
                return;
            case 3:
                xi9Var.c.a(o(), 0, 2);
                return;
            case 4:
                wod wodVar2 = xi9Var.c;
                dpd o2 = o();
                wodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = wodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", wodVar2.p());
                } catch (JSONException unused2) {
                }
                wodVar2.n(l2, jSONObject2.toString());
                wodVar2.r.a(l2, o2);
                return;
            case 5:
                wod wodVar3 = xi9Var.c;
                dpd o3 = o();
                wodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = wodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", wodVar3.p());
                } catch (JSONException unused3) {
                }
                wodVar3.n(l3, jSONObject3.toString());
                wodVar3.k.a(l3, o3);
                return;
            default:
                wod wodVar4 = xi9Var.c;
                dpd o4 = o();
                wodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = wodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", wodVar4.p());
                } catch (JSONException unused4) {
                }
                wodVar4.n(l4, jSONObject4.toString());
                wodVar4.l.a(l4, o4);
                return;
        }
    }

    public uld(xi9 xi9Var, byte b) {
        super(xi9Var, false);
        this.r = b;
        this.s = xi9Var;
    }
}
