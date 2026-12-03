package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class k75 {
    public final int a;
    public final long b;
    public final l75 c;

    public k75(l75 l75Var, int i, long j) {
        this.c = l75Var;
        this.a = i;
        this.b = j;
    }

    public final void a(h5d h5dVar, l5d l5dVar, l5d l5dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (l5dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(l5dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (l5dVar2 != null) {
            obj = Integer.valueOf(l5dVar2.b());
        }
        sb.append(obj);
        ol.d3(new dt6(this.c, h5dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(h5d h5dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ue4.b(sb.toString());
        try {
            ol.d3(new dt6(this, h5dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            ol.d3(new ej7(this, h5dVar, i, (byte) 29));
        }
    }
}
