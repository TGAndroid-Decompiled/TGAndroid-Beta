package defpackage;

import org.json.JSONException;
public final class ob5 {
    public final int a;
    public final long b;
    public final pb5 c;

    public ob5(pb5 pb5Var, int i, long j) {
        this.c = pb5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(e0g e0gVar, i0g i0gVar, i0g i0gVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (i0gVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(i0gVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (i0gVar2 != null) {
            obj = Integer.valueOf(i0gVar2.b());
        }
        sb.append(obj);
        nm.h3(new ww6(this.c, e0gVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(e0g e0gVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ug4.b(sb.toString());
        try {
            nm.h3(new ww6(this, e0gVar, i, j0i.c(str), (byte) 26));
        } catch (JSONException unused) {
            nm.h3(new nb5(this, e0gVar, i, (byte) 0));
        }
    }
}
