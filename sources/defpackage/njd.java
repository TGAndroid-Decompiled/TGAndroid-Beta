package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class njd extends erd {
    public final byte r;
    public final ph9 s;

    public njd(ph9 ph9Var) {
        super(ph9Var, true);
        this.r = (byte) 4;
        this.s = ph9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        ph9 ph9Var = this.s;
        switch (b) {
            case 0:
                qmd qmdVar = ph9Var.c;
                xmd o = o();
                qmdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = qmdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    p57 p57Var = qmdVar.f;
                    if (p57Var != null) {
                        jSONObject.put("mediaSessionId", p57Var.b);
                    }
                } catch (JSONException unused) {
                }
                qmdVar.n(l, jSONObject.toString());
                qmdVar.p.a(l, o);
                return;
            case 1:
                ph9Var.c.a(o(), -1, null);
                return;
            case 2:
                ph9Var.c.a(o(), 1, null);
                return;
            case 3:
                ph9Var.c.a(o(), 0, 2);
                return;
            case 4:
                qmd qmdVar2 = ph9Var.c;
                xmd o2 = o();
                qmdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = qmdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", qmdVar2.p());
                } catch (JSONException unused2) {
                }
                qmdVar2.n(l2, jSONObject2.toString());
                qmdVar2.r.a(l2, o2);
                return;
            case 5:
                qmd qmdVar3 = ph9Var.c;
                xmd o3 = o();
                qmdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = qmdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", qmdVar3.p());
                } catch (JSONException unused3) {
                }
                qmdVar3.n(l3, jSONObject3.toString());
                qmdVar3.k.a(l3, o3);
                return;
            default:
                qmd qmdVar4 = ph9Var.c;
                xmd o4 = o();
                qmdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = qmdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", qmdVar4.p());
                } catch (JSONException unused4) {
                }
                qmdVar4.n(l4, jSONObject4.toString());
                qmdVar4.l.a(l4, o4);
                return;
        }
    }

    public njd(ph9 ph9Var, byte b) {
        super(ph9Var, false);
        this.r = b;
        this.s = ph9Var;
    }
}
