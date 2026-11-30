package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class ffd extends umd {
    public final byte r;
    public final kd9 s;

    public ffd(kd9 kd9Var) {
        super(kd9Var, true);
        this.r = (byte) 4;
        this.s = kd9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        kd9 kd9Var = this.s;
        switch (b) {
            case 0:
                gid gidVar = kd9Var.c;
                nid o = o();
                gidVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = gidVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    o27 o27Var = gidVar.f;
                    if (o27Var != null) {
                        jSONObject.put("mediaSessionId", o27Var.b);
                    }
                } catch (JSONException unused) {
                }
                gidVar.n(l, jSONObject.toString());
                gidVar.p.a(l, o);
                return;
            case 1:
                kd9Var.c.a(o(), -1, null);
                return;
            case 2:
                kd9Var.c.a(o(), 1, null);
                return;
            case 3:
                kd9Var.c.a(o(), 0, 2);
                return;
            case 4:
                gid gidVar2 = kd9Var.c;
                nid o2 = o();
                gidVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = gidVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", gidVar2.p());
                } catch (JSONException unused2) {
                }
                gidVar2.n(l2, jSONObject2.toString());
                gidVar2.r.a(l2, o2);
                return;
            case 5:
                gid gidVar3 = kd9Var.c;
                nid o3 = o();
                gidVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = gidVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", gidVar3.p());
                } catch (JSONException unused3) {
                }
                gidVar3.n(l3, jSONObject3.toString());
                gidVar3.k.a(l3, o3);
                return;
            default:
                gid gidVar4 = kd9Var.c;
                nid o4 = o();
                gidVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = gidVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", gidVar4.p());
                } catch (JSONException unused4) {
                }
                gidVar4.n(l4, jSONObject4.toString());
                gidVar4.l.a(l4, o4);
                return;
        }
    }

    public ffd(kd9 kd9Var, byte b) {
        super(kd9Var, false);
        this.r = b;
        this.s = kd9Var;
    }
}
