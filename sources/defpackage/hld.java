package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class hld extends wsd {
    public final byte r;
    public final ri9 s;

    public hld(ri9 ri9Var) {
        super(ri9Var, true);
        this.r = (byte) 4;
        this.s = ri9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        ri9 ri9Var = this.s;
        switch (b) {
            case 0:
                iod iodVar = ri9Var.c;
                pod o = o();
                iodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = iodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    k67 k67Var = iodVar.f;
                    if (k67Var != null) {
                        jSONObject.put("mediaSessionId", k67Var.b);
                    }
                } catch (JSONException unused) {
                }
                iodVar.n(l, jSONObject.toString());
                iodVar.p.a(l, o);
                return;
            case 1:
                ri9Var.c.a(o(), -1, null);
                return;
            case 2:
                ri9Var.c.a(o(), 1, null);
                return;
            case 3:
                ri9Var.c.a(o(), 0, 2);
                return;
            case 4:
                iod iodVar2 = ri9Var.c;
                pod o2 = o();
                iodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = iodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", iodVar2.p());
                } catch (JSONException unused2) {
                }
                iodVar2.n(l2, jSONObject2.toString());
                iodVar2.r.a(l2, o2);
                return;
            case 5:
                iod iodVar3 = ri9Var.c;
                pod o3 = o();
                iodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = iodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", iodVar3.p());
                } catch (JSONException unused3) {
                }
                iodVar3.n(l3, jSONObject3.toString());
                iodVar3.k.a(l3, o3);
                return;
            default:
                iod iodVar4 = ri9Var.c;
                pod o4 = o();
                iodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = iodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", iodVar4.p());
                } catch (JSONException unused4) {
                }
                iodVar4.n(l4, jSONObject4.toString());
                iodVar4.l.a(l4, o4);
                return;
        }
    }

    public hld(ri9 ri9Var, byte b) {
        super(ri9Var, false);
        this.r = b;
        this.s = ri9Var;
    }
}
