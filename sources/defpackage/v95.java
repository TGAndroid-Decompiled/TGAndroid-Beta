package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class v95 {
    public final int a;
    public final long b;
    public final w95 c;

    public v95(w95 w95Var, int i, long j) {
        this.c = w95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(k9d k9dVar, o9d o9dVar, o9d o9dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (o9dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(o9dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (o9dVar2 != null) {
            obj = Integer.valueOf(o9dVar2.b());
        }
        sb.append(obj);
        bm.f3(new jv6(this.c, k9dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(k9d k9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zf4.b(sb.toString());
        try {
            bm.f3(new jv6(this, k9dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new ml7(this, k9dVar, i, (byte) 29));
        }
    }
}
