package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class fgd extends vnd {
    public final byte r;
    public final le9 s;

    public fgd(le9 le9Var) {
        super(le9Var, true);
        this.r = (byte) 4;
        this.s = le9Var;
    }

    @Override
    public final void n() {
        byte b = this.r;
        le9 le9Var = this.s;
        switch (b) {
            case 0:
                gjd gjdVar = le9Var.c;
                njd o = o();
                gjdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = gjdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put("type", "GET_STATUS");
                    m37 m37Var = gjdVar.f;
                    if (m37Var != null) {
                        jSONObject.put("mediaSessionId", m37Var.b);
                    }
                } catch (JSONException unused) {
                }
                gjdVar.n(l, jSONObject.toString());
                gjdVar.p.a(l, o);
                return;
            case 1:
                le9Var.c.a(o(), -1, null);
                return;
            case 2:
                le9Var.c.a(o(), 1, null);
                return;
            case 3:
                le9Var.c.a(o(), 0, 2);
                return;
            case 4:
                gjd gjdVar2 = le9Var.c;
                njd o2 = o();
                gjdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = gjdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", gjdVar2.p());
                } catch (JSONException unused2) {
                }
                gjdVar2.n(l2, jSONObject2.toString());
                gjdVar2.r.a(l2, o2);
                return;
            case 5:
                gjd gjdVar3 = le9Var.c;
                njd o3 = o();
                gjdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = gjdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", gjdVar3.p());
                } catch (JSONException unused3) {
                }
                gjdVar3.n(l3, jSONObject3.toString());
                gjdVar3.k.a(l3, o3);
                return;
            default:
                gjd gjdVar4 = le9Var.c;
                njd o4 = o();
                gjdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = gjdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put("type", "PLAY");
                    jSONObject4.put("mediaSessionId", gjdVar4.p());
                } catch (JSONException unused4) {
                }
                gjdVar4.n(l4, jSONObject4.toString());
                gjdVar4.l.a(l4, o4);
                return;
        }
    }

    public fgd(le9 le9Var, byte b) {
        super(le9Var, false);
        this.r = b;
        this.s = le9Var;
    }
}
