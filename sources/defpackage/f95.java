package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class f95 {
    public final int a;
    public final long b;
    public final g95 c;

    public f95(g95 g95Var, int i, long j) {
        this.c = g95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(y7d y7dVar, c8d c8dVar, c8d c8dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (c8dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(c8dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (c8dVar2 != null) {
            obj = Integer.valueOf(c8dVar2.b());
        }
        sb.append(obj);
        bm.f3(new av6(this.c, y7dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(y7d y7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        mf4.b(sb.toString());
        try {
            bm.f3(new av6(this, y7dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new cl7(this, y7dVar, i, (byte) 29));
        }
    }
}
