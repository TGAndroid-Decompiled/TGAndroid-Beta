package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class mxd extends w4e {
    public final byte r;
    public final lq9 s;

    public mxd(lq9 lq9Var) {
        super(lq9Var, true);
        this.r = (byte) 4;
        this.s = lq9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        lq9 lq9Var = this.s;
        switch (b) {
            case 0:
                j0e j0eVar = lq9Var.c;
                q0e o = o();
                j0eVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = j0eVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    ed7 ed7Var = j0eVar.f;
                    if (ed7Var != null) {
                        jSONObject.put("mediaSessionId", ed7Var.b);
                    }
                } catch (JSONException unused) {
                }
                j0eVar.n(l, jSONObject.toString());
                j0eVar.p.a(l, o);
                return;
            case 1:
                lq9Var.c.a(o(), -1, null);
                return;
            case 2:
                lq9Var.c.a(o(), 1, null);
                return;
            case 3:
                lq9Var.c.a(o(), 0, 2);
                return;
            case 4:
                j0e j0eVar2 = lq9Var.c;
                q0e o2 = o();
                j0eVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = j0eVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", j0eVar2.p());
                } catch (JSONException unused2) {
                }
                j0eVar2.n(l2, jSONObject2.toString());
                j0eVar2.r.a(l2, o2);
                return;
            case 5:
                j0e j0eVar3 = lq9Var.c;
                q0e o3 = o();
                j0eVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = j0eVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", j0eVar3.p());
                } catch (JSONException unused3) {
                }
                j0eVar3.n(l3, jSONObject3.toString());
                j0eVar3.k.a(l3, o3);
                return;
            default:
                j0e j0eVar4 = lq9Var.c;
                q0e o4 = o();
                j0eVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = j0eVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", j0eVar4.p());
                } catch (JSONException unused4) {
                }
                j0eVar4.n(l4, jSONObject4.toString());
                j0eVar4.l.a(l4, o4);
                return;
        }
    }

    public mxd(lq9 lq9Var, byte b) {
        super(lq9Var, false);
        this.r = b;
        this.s = lq9Var;
    }
}
