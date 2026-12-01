package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class igd extends ynd {
    public final byte r;
    public final oe9 s;

    public igd(oe9 oe9Var) {
        super(oe9Var, true);
        this.r = (byte) 4;
        this.s = oe9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        oe9 oe9Var = this.s;
        switch (b) {
            case 0:
                jjd jjdVar = oe9Var.c;
                qjd o = o();
                jjdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = jjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    n37 n37Var = jjdVar.f;
                    if (n37Var != null) {
                        jSONObject.put("mediaSessionId", n37Var.b);
                    }
                } catch (JSONException unused) {
                }
                jjdVar.n(l, jSONObject.toString());
                jjdVar.p.a(l, o);
                return;
            case 1:
                oe9Var.c.a(o(), -1, null);
                return;
            case 2:
                oe9Var.c.a(o(), 1, null);
                return;
            case 3:
                oe9Var.c.a(o(), 0, 2);
                return;
            case 4:
                jjd jjdVar2 = oe9Var.c;
                qjd o2 = o();
                jjdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = jjdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", jjdVar2.p());
                } catch (JSONException unused2) {
                }
                jjdVar2.n(l2, jSONObject2.toString());
                jjdVar2.r.a(l2, o2);
                return;
            case 5:
                jjd jjdVar3 = oe9Var.c;
                qjd o3 = o();
                jjdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = jjdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", jjdVar3.p());
                } catch (JSONException unused3) {
                }
                jjdVar3.n(l3, jSONObject3.toString());
                jjdVar3.k.a(l3, o3);
                return;
            default:
                jjd jjdVar4 = oe9Var.c;
                qjd o4 = o();
                jjdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = jjdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", jjdVar4.p());
                } catch (JSONException unused4) {
                }
                jjdVar4.n(l4, jSONObject4.toString());
                jjdVar4.l.a(l4, o4);
                return;
        }
    }

    public igd(oe9 oe9Var, byte b) {
        super(oe9Var, false);
        this.r = b;
        this.s = oe9Var;
    }
}
