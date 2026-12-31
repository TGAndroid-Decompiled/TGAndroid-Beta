package defpackage;

import org.json.JSONException;
public final class u85 {
    public final int a;
    public final long b;
    public final v85 c;

    public u85(v85 v85Var, int i, long j) {
        this.c = v85Var;
        this.a = i;
        this.b = j;
    }

    public final void a(x7g x7gVar, b8g b8gVar, b8g b8gVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (b8gVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(b8gVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (b8gVar2 != null) {
            obj = Integer.valueOf(b8gVar2.b());
        }
        sb.append(obj);
        pm.h3(new jt6(this.c, x7gVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(x7g x7gVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        qe4.b(sb.toString());
        try {
            pm.h3(new jt6(this, x7gVar, i, l8i.c(str), (byte) 26));
        } catch (JSONException unused) {
            pm.h3(new t85(this, x7gVar, i, (byte) 0));
        }
    }
}
