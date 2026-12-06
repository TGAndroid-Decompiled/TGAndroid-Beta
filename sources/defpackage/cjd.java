package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class cjd extends sqd {
    public final byte r;
    public final vg9 s;

    public cjd(vg9 vg9Var) {
        super(vg9Var, true);
        this.r = (byte) 4;
        this.s = vg9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        vg9 vg9Var = this.s;
        switch (b) {
            case 0:
                emd emdVar = vg9Var.c;
                lmd o = o();
                emdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = emdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    x47 x47Var = emdVar.f;
                    if (x47Var != null) {
                        jSONObject.put("mediaSessionId", x47Var.b);
                    }
                } catch (JSONException unused) {
                }
                emdVar.n(l, jSONObject.toString());
                emdVar.p.a(l, o);
                return;
            case 1:
                vg9Var.c.a(o(), -1, null);
                return;
            case 2:
                vg9Var.c.a(o(), 1, null);
                return;
            case 3:
                vg9Var.c.a(o(), 0, 2);
                return;
            case 4:
                emd emdVar2 = vg9Var.c;
                lmd o2 = o();
                emdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = emdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", emdVar2.p());
                } catch (JSONException unused2) {
                }
                emdVar2.n(l2, jSONObject2.toString());
                emdVar2.r.a(l2, o2);
                return;
            case 5:
                emd emdVar3 = vg9Var.c;
                lmd o3 = o();
                emdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = emdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", emdVar3.p());
                } catch (JSONException unused3) {
                }
                emdVar3.n(l3, jSONObject3.toString());
                emdVar3.k.a(l3, o3);
                return;
            default:
                emd emdVar4 = vg9Var.c;
                lmd o4 = o();
                emdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = emdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", emdVar4.p());
                } catch (JSONException unused4) {
                }
                emdVar4.n(l4, jSONObject4.toString());
                emdVar4.l.a(l4, o4);
                return;
        }
    }

    public cjd(vg9 vg9Var, byte b) {
        super(vg9Var, false);
        this.r = b;
        this.s = vg9Var;
    }
}
