package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class cif extends mpf {
    public final byte r;
    public final fr9 s;

    public cif(fr9 fr9Var) {
        super(fr9Var, true);
        this.r = (byte) 4;
        this.s = fr9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        fr9 fr9Var = this.s;
        switch (b) {
            case 0:
                zkf zkfVar = fr9Var.c;
                glf o = o();
                zkfVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = zkfVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    ld7 ld7Var = zkfVar.f;
                    if (ld7Var != null) {
                        jSONObject.put("mediaSessionId", ld7Var.b);
                    }
                } catch (JSONException unused) {
                }
                zkfVar.n(l, jSONObject.toString());
                zkfVar.p.a(l, o);
                return;
            case 1:
                fr9Var.c.a(o(), -1, null);
                return;
            case 2:
                fr9Var.c.a(o(), 1, null);
                return;
            case 3:
                fr9Var.c.a(o(), 0, 2);
                return;
            case 4:
                zkf zkfVar2 = fr9Var.c;
                glf o2 = o();
                zkfVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = zkfVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", zkfVar2.p());
                } catch (JSONException unused2) {
                }
                zkfVar2.n(l2, jSONObject2.toString());
                zkfVar2.r.a(l2, o2);
                return;
            case 5:
                zkf zkfVar3 = fr9Var.c;
                glf o3 = o();
                zkfVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = zkfVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", zkfVar3.p());
                } catch (JSONException unused3) {
                }
                zkfVar3.n(l3, jSONObject3.toString());
                zkfVar3.k.a(l3, o3);
                return;
            default:
                zkf zkfVar4 = fr9Var.c;
                glf o4 = o();
                zkfVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = zkfVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", zkfVar4.p());
                } catch (JSONException unused4) {
                }
                zkfVar4.n(l4, jSONObject4.toString());
                zkfVar4.l.a(l4, o4);
                return;
        }
    }

    public cif(fr9 fr9Var, byte b) {
        super(fr9Var, false);
        this.r = b;
        this.s = fr9Var;
    }
}
