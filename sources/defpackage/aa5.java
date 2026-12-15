package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class aa5 {
    public final int a;
    public final long b;
    public final ba5 c;

    public aa5(ba5 ba5Var, int i, long j) {
        this.c = ba5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(x9d x9dVar, bad badVar, bad badVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (badVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(badVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (badVar2 != null) {
            obj = Integer.valueOf(badVar2.b());
        }
        sb.append(obj);
        bm.f3(new pv6(this.c, x9dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(x9d x9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        cg4.b(sb.toString());
        try {
            bm.f3(new pv6(this, x9dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new sl7(this, x9dVar, i, (byte) 29));
        }
    }
}
