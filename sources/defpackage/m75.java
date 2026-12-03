package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class m75 {
    public final int a;
    public final long b;
    public final n75 c;

    public m75(n75 n75Var, int i, long j) {
        this.c = n75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(i5d i5dVar, m5d m5dVar, m5d m5dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (m5dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(m5dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (m5dVar2 != null) {
            obj = Integer.valueOf(m5dVar2.b());
        }
        sb.append(obj);
        pl.e3(new ft6(this.c, i5dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(i5d i5dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ve4.b(sb.toString());
        try {
            pl.e3(new ft6(this, i5dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            pl.e3(new fj7(this, i5dVar, i, (byte) 29));
        }
    }
}
