package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class u75 {
    public final int a;
    public final long b;
    public final v75 c;

    public u75(v75 v75Var, int i, long j) {
        this.c = v75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(x6d x6dVar, b7d b7dVar, b7d b7dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (b7dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(b7dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (b7dVar2 != null) {
            obj = Integer.valueOf(b7dVar2.b());
        }
        sb.append(obj);
        pl.e3(new pt6(this.c, x6dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(x6d x6dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ef4.b(sb.toString());
        try {
            pl.e3(new pt6(this, x6dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            pl.e3(new qj7(this, x6dVar, i, (byte) 29));
        }
    }
}
