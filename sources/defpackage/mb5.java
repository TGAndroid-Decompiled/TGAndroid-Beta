package defpackage;

import org.json.JSONException;
public final class mb5 {
    public final int a;
    public final long b;
    public final nb5 c;

    public mb5(nb5 nb5Var, int i, long j) {
        this.c = nb5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(jwf jwfVar, nwf nwfVar, nwf nwfVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (nwfVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(nwfVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (nwfVar2 != null) {
            obj = Integer.valueOf(nwfVar2.b());
        }
        sb.append(obj);
        nm.h3(new qv6(this.c, jwfVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(jwf jwfVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        tg4.b(sb.toString());
        try {
            nm.h3(new qv6(this, jwfVar, i, twh.c(str), (byte) 26));
        } catch (JSONException unused) {
            nm.h3(new lb5(this, jwfVar, i, (byte) 0));
        }
    }
}
