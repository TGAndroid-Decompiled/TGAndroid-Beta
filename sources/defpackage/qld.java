package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class qld extends gtd {
    public final byte r;
    public final ui9 s;

    public qld(ui9 ui9Var) {
        super(ui9Var, true);
        this.r = (byte) 4;
        this.s = ui9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        ui9 ui9Var = this.s;
        switch (b) {
            case 0:
                sod sodVar = ui9Var.c;
                zod o = o();
                sodVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = sodVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    n67 n67Var = sodVar.f;
                    if (n67Var != null) {
                        jSONObject.put("mediaSessionId", n67Var.b);
                    }
                } catch (JSONException unused) {
                }
                sodVar.n(l, jSONObject.toString());
                sodVar.p.a(l, o);
                return;
            case 1:
                ui9Var.c.a(o(), -1, null);
                return;
            case 2:
                ui9Var.c.a(o(), 1, null);
                return;
            case 3:
                ui9Var.c.a(o(), 0, 2);
                return;
            case 4:
                sod sodVar2 = ui9Var.c;
                zod o2 = o();
                sodVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = sodVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", sodVar2.p());
                } catch (JSONException unused2) {
                }
                sodVar2.n(l2, jSONObject2.toString());
                sodVar2.r.a(l2, o2);
                return;
            case 5:
                sod sodVar3 = ui9Var.c;
                zod o3 = o();
                sodVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = sodVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", sodVar3.p());
                } catch (JSONException unused3) {
                }
                sodVar3.n(l3, jSONObject3.toString());
                sodVar3.k.a(l3, o3);
                return;
            default:
                sod sodVar4 = ui9Var.c;
                zod o4 = o();
                sodVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = sodVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", sodVar4.p());
                } catch (JSONException unused4) {
                }
                sodVar4.n(l4, jSONObject4.toString());
                sodVar4.l.a(l4, o4);
                return;
        }
    }

    public qld(ui9 ui9Var, byte b) {
        super(ui9Var, false);
        this.r = b;
        this.s = ui9Var;
    }
}
