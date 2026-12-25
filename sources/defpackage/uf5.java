package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class uf5 {
    public final int a;
    public final long b;
    public final vf5 c;

    public uf5(vf5 vf5Var, int i, long j) {
        this.c = vf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(lld lldVar, pld pldVar, pld pldVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (pldVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(pldVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (pldVar2 != null) {
            obj = Integer.valueOf(pldVar2.b());
        }
        sb.append(obj);
        cn.g3(new g27(this.c, lldVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(lld lldVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        rk4.b(sb.toString());
        try {
            cn.g3(new g27(this, lldVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cn.g3(new tf5(this, lldVar, i, (byte) 0));
        }
    }
}
