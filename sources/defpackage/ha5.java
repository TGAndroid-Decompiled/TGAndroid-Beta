package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class ha5 {
    public final int a;
    public final long b;
    public final ia5 c;

    public ha5(ia5 ia5Var, int i, long j) {
        this.c = ia5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(cdd cddVar, gdd gddVar, gdd gddVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (gddVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(gddVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (gddVar2 != null) {
            obj = Integer.valueOf(gddVar2.b());
        }
        sb.append(obj);
        bm.g3(new rw6(this.c, cddVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(cdd cddVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zf4.b(sb.toString());
        try {
            bm.g3(new rw6(this, cddVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.g3(new ga5(this, cddVar, i, (byte) 0));
        }
    }
}
