package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class vjd extends lrd {
    public final byte r;
    public final yh9 s;

    public vjd(yh9 yh9Var) {
        super(yh9Var, true);
        this.r = (byte) 4;
        this.s = yh9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        yh9 yh9Var = this.s;
        switch (b) {
            case 0:
                xmd xmdVar = yh9Var.c;
                end o = o();
                xmdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = xmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    b67 b67Var = xmdVar.f;
                    if (b67Var != null) {
                        jSONObject.put("mediaSessionId", b67Var.b);
                    }
                } catch (JSONException unused) {
                }
                xmdVar.n(l, jSONObject.toString());
                xmdVar.p.a(l, o);
                return;
            case 1:
                yh9Var.c.a(o(), -1, null);
                return;
            case 2:
                yh9Var.c.a(o(), 1, null);
                return;
            case 3:
                yh9Var.c.a(o(), 0, 2);
                return;
            case 4:
                xmd xmdVar2 = yh9Var.c;
                end o2 = o();
                xmdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = xmdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", xmdVar2.p());
                } catch (JSONException unused2) {
                }
                xmdVar2.n(l2, jSONObject2.toString());
                xmdVar2.r.a(l2, o2);
                return;
            case 5:
                xmd xmdVar3 = yh9Var.c;
                end o3 = o();
                xmdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = xmdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", xmdVar3.p());
                } catch (JSONException unused3) {
                }
                xmdVar3.n(l3, jSONObject3.toString());
                xmdVar3.k.a(l3, o3);
                return;
            default:
                xmd xmdVar4 = yh9Var.c;
                end o4 = o();
                xmdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = xmdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", xmdVar4.p());
                } catch (JSONException unused4) {
                }
                xmdVar4.n(l4, jSONObject4.toString());
                xmdVar4.l.a(l4, o4);
                return;
        }
    }

    public vjd(yh9 yh9Var, byte b) {
        super(yh9Var, false);
        this.r = b;
        this.s = yh9Var;
    }
}
