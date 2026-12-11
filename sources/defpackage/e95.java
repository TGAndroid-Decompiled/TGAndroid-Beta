package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class e95 {
    public final int a;
    public final long b;
    public final f95 c;

    public e95(f95 f95Var, int i, long j) {
        this.c = f95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(p7d p7dVar, t7d t7dVar, t7d t7dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (t7dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(t7dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (t7dVar2 != null) {
            obj = Integer.valueOf(t7dVar2.b());
        }
        sb.append(obj);
        am.f3(new ou6(this.c, p7dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(p7d p7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        lf4.b(sb.toString());
        try {
            am.f3(new ou6(this, p7dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            am.f3(new pk7(this, p7dVar, i, (byte) 29));
        }
    }
}
