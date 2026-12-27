package defpackage;

import org.json.JSONException;
public final class qf5 {
    public final int a;
    public final long b;
    public final rf5 c;

    public qf5(rf5 rf5Var, int i, long j) {
        this.c = rf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(z5f z5fVar, d6f d6fVar, d6f d6fVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (d6fVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(d6fVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (d6fVar2 != null) {
            obj = Integer.valueOf(d6fVar2.b());
        }
        sb.append(obj);
        an.h3(new n27(this.c, z5fVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(z5f z5fVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        mk4.b(sb.toString());
        try {
            an.h3(new n27(this, z5fVar, i, d6h.c(str), (byte) 26));
        } catch (JSONException unused) {
            an.h3(new pf5(this, z5fVar, i, (byte) 0));
        }
    }
}
