package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class a85 {
    public final int a;
    public final long b;
    public final b85 c;

    public a85(b85 b85Var, int i, long j) {
        this.c = b85Var;
        this.a = i;
        this.b = j;
    }

    public final void a(e7d e7dVar, i7d i7dVar, i7d i7dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (i7dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(i7dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (i7dVar2 != null) {
            obj = Integer.valueOf(i7dVar2.b());
        }
        sb.append(obj);
        ul.e3(new vt6(this.c, e7dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(e7d e7dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        if4.b(sb.toString());
        try {
            ul.e3(new vt6(this, e7dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            ul.e3(new wj7(this, e7dVar, i, (byte) 29));
        }
    }
}
