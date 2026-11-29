package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class l55 {
    public final int a;
    public final long b;
    public final m55 c;

    public l55(m55 m55Var, int i, long j) {
        this.c = m55Var;
        this.a = i;
        this.b = j;
    }

    public final void a(y1d y1dVar, c2d c2dVar, c2d c2dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (c2dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(c2dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (c2dVar2 != null) {
            obj = Integer.valueOf(c2dVar2.b());
        }
        sb.append(obj);
        hm.c3(new er6(this.c, y1dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(y1d y1dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        fd4.b(sb.toString());
        try {
            hm.c3(new er6(this, y1dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            hm.c3(new eh7(this, y1dVar, i, (byte) 29));
        }
    }
}
