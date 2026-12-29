package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class dcg extends mjg {
    public final byte r;
    public final sj9 s;

    public dcg(sj9 sj9Var) {
        super(sj9Var, true);
        this.r = (byte) 4;
        this.s = sj9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        sj9 sj9Var = this.s;
        switch (b) {
            case 0:
                bfg bfgVar = sj9Var.c;
                ifg o = o();
                bfgVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = bfgVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    v77 v77Var = bfgVar.f;
                    if (v77Var != null) {
                        jSONObject.put("mediaSessionId", v77Var.b);
                    }
                } catch (JSONException unused) {
                }
                bfgVar.n(l, jSONObject.toString());
                bfgVar.p.a(l, o);
                return;
            case 1:
                sj9Var.c.a(o(), -1, null);
                return;
            case 2:
                sj9Var.c.a(o(), 1, null);
                return;
            case 3:
                sj9Var.c.a(o(), 0, 2);
                return;
            case 4:
                bfg bfgVar2 = sj9Var.c;
                ifg o2 = o();
                bfgVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = bfgVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", bfgVar2.p());
                } catch (JSONException unused2) {
                }
                bfgVar2.n(l2, jSONObject2.toString());
                bfgVar2.r.a(l2, o2);
                return;
            case 5:
                bfg bfgVar3 = sj9Var.c;
                ifg o3 = o();
                bfgVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = bfgVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", bfgVar3.p());
                } catch (JSONException unused3) {
                }
                bfgVar3.n(l3, jSONObject3.toString());
                bfgVar3.k.a(l3, o3);
                return;
            default:
                bfg bfgVar4 = sj9Var.c;
                ifg o4 = o();
                bfgVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = bfgVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", bfgVar4.p());
                } catch (JSONException unused4) {
                }
                bfgVar4.n(l4, jSONObject4.toString());
                bfgVar4.l.a(l4, o4);
                return;
        }
    }

    public dcg(sj9 sj9Var, byte b) {
        super(sj9Var, false);
        this.r = b;
        this.s = sj9Var;
    }
}
