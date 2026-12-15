package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class sld extends itd {
    public final byte r;
    public final vi9 s;

    public sld(vi9 vi9Var) {
        super(vi9Var, true);
        this.r = (byte) 4;
        this.s = vi9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        vi9 vi9Var = this.s;
        switch (b) {
            case 0:
                uod uodVar = vi9Var.c;
                bpd o = o();
                uodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = uodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    o67 o67Var = uodVar.f;
                    if (o67Var != null) {
                        jSONObject.put("mediaSessionId", o67Var.b);
                    }
                } catch (JSONException unused) {
                }
                uodVar.n(l, jSONObject.toString());
                uodVar.p.a(l, o);
                return;
            case 1:
                vi9Var.c.a(o(), -1, null);
                return;
            case 2:
                vi9Var.c.a(o(), 1, null);
                return;
            case 3:
                vi9Var.c.a(o(), 0, 2);
                return;
            case 4:
                uod uodVar2 = vi9Var.c;
                bpd o2 = o();
                uodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = uodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", uodVar2.p());
                } catch (JSONException unused2) {
                }
                uodVar2.n(l2, jSONObject2.toString());
                uodVar2.r.a(l2, o2);
                return;
            case 5:
                uod uodVar3 = vi9Var.c;
                bpd o3 = o();
                uodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = uodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", uodVar3.p());
                } catch (JSONException unused3) {
                }
                uodVar3.n(l3, jSONObject3.toString());
                uodVar3.k.a(l3, o3);
                return;
            default:
                uod uodVar4 = vi9Var.c;
                bpd o4 = o();
                uodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = uodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", uodVar4.p());
                } catch (JSONException unused4) {
                }
                uodVar4.n(l4, jSONObject4.toString());
                uodVar4.l.a(l4, o4);
                return;
        }
    }

    public sld(vi9 vi9Var, byte b) {
        super(vi9Var, false);
        this.r = b;
        this.s = vi9Var;
    }
}
