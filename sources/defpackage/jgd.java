package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class jgd extends znd {
    public final byte r;
    public final pe9 s;

    public jgd(pe9 pe9Var) {
        super(pe9Var, true);
        this.r = (byte) 4;
        this.s = pe9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        pe9 pe9Var = this.s;
        switch (b) {
            case 0:
                kjd kjdVar = pe9Var.c;
                rjd o = o();
                kjdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = kjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    m37 m37Var = kjdVar.f;
                    if (m37Var != null) {
                        jSONObject.put("mediaSessionId", m37Var.b);
                    }
                } catch (JSONException unused) {
                }
                kjdVar.n(l, jSONObject.toString());
                kjdVar.p.a(l, o);
                return;
            case 1:
                pe9Var.c.a(o(), -1, null);
                return;
            case 2:
                pe9Var.c.a(o(), 1, null);
                return;
            case 3:
                pe9Var.c.a(o(), 0, 2);
                return;
            case 4:
                kjd kjdVar2 = pe9Var.c;
                rjd o2 = o();
                kjdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = kjdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", kjdVar2.p());
                } catch (JSONException unused2) {
                }
                kjdVar2.n(l2, jSONObject2.toString());
                kjdVar2.r.a(l2, o2);
                return;
            case 5:
                kjd kjdVar3 = pe9Var.c;
                rjd o3 = o();
                kjdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = kjdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", kjdVar3.p());
                } catch (JSONException unused3) {
                }
                kjdVar3.n(l3, jSONObject3.toString());
                kjdVar3.k.a(l3, o3);
                return;
            default:
                kjd kjdVar4 = pe9Var.c;
                rjd o4 = o();
                kjdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = kjdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", kjdVar4.p());
                } catch (JSONException unused4) {
                }
                kjdVar4.n(l4, jSONObject4.toString());
                kjdVar4.l.a(l4, o4);
                return;
        }
    }

    public jgd(pe9 pe9Var, byte b) {
        super(pe9Var, false);
        this.r = b;
        this.s = pe9Var;
    }
}
